import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

class Build {
    public static void main(String[] args) throws Exception {
        Path input = Path.of(args[0]), output = Path.of(args[1]);
        ClassNode helper = new ClassNode();
        new ClassReader(Files.readAllBytes(Path.of("OverlayMatch.class"))).accept(helper, 0);
        MethodNode match = helper.methods.stream().filter(m -> m.name.equals("isTcgOverlay")).findFirst().orElseThrow();
        final String mod = "lt/pokeRemoveIcons/PokeRemoveIcons";
        int replacements = 0;
        Path tmp = Files.createTempFile(output.getParent(), "icons-", ".jar");
        try {
            try (ZipFile src = new ZipFile(input.toFile()); ZipOutputStream dst = new ZipOutputStream(Files.newOutputStream(tmp))) {
                for (ZipEntry e : Collections.list(src.entries())) {
                    ZipEntry result = new ZipEntry(e.getName());
                    result.setTime(e.getTime());
                    dst.putNextEntry(result);
                    byte[] data = src.getInputStream(e).readAllBytes();
                    if (e.getName().equals(mod + ".class")) {
                        ClassNode c = new ClassNode();
                        new ClassReader(data).accept(c,0);
                        for (MethodNode m : c.methods) {
                            for (AbstractInsnNode n : m.instructions.toArray()) {
                                if (n instanceof TypeInsnNode t && t.getOpcode()==Opcodes.INSTANCEOF &&
                                    t.desc.equals("com/pixelmonmod/tcg/gui/GuiTCGOverlay")) {
                                    m.instructions.set(n,new MethodInsnNode(Opcodes.INVOKESTATIC, mod, match.name, match.desc, false));
                                    replacements++;
                                }
                            }
                        }
                        c.methods.add(match);
                        ClassWriter cw = new ClassWriter(0);
                        c.accept(cw);
                        data = cw.toByteArray();
                    }
                    dst.write(data);
                    dst.closeEntry();
                }
            }
            if (replacements != 1) throw new IOException("Unexpected mod version");
            Files.move(tmp,output,StandardCopyOption.REPLACE_EXISTING);
        } finally { Files.deleteIfExists(tmp); }
    }
}
