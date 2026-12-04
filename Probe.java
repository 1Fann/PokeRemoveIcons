import com.pixelmonmod.pixelmon.client.ClientProxy;
import com.pixelmonmod.pixelmon.client.gui.GuiPixelmonOverlay;
import lt.pokeRemoveIcons.PokeRemoveIcons;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.*;

class Probe {
    public static void main(String[] args) throws Exception {
        Object ordinary = new Object(), overlay = null, child = null;
        MinecraftForge.EVENT_BUS.register(ordinary);
        MinecraftForge.EVENT_BUS.register(ClientProxy.wikiKeyBind);
        String className="com.pixelmonmod.tcg.gui.GuiTCGOverlay";
        if (args[0].equals("present")) {
            overlay=Class.forName(className).newInstance();
            child=Class.forName(className+"$Child").newInstance();
            MinecraftForge.EVENT_BUS.register(overlay);
            MinecraftForge.EVENT_BUS.register(child);
        } else {
            try { Class.forName(className); throw new AssertionError("TCG on classpath"); }
            catch (ClassNotFoundException expected) {}
        }
        GuiPixelmonOverlay.icons.add("test-icon");
        PokeRemoveIcons mod=new PokeRemoveIcons();
        mod.preInit(new FMLPreInitializationEvent());
        mod.init(new FMLInitializationEvent());
        if (!GuiPixelmonOverlay.icons.isEmpty() || MinecraftForge.EVENT_BUS.contains(ClientProxy.wikiKeyBind)
            || !MinecraftForge.EVENT_BUS.contains(ordinary) || (overlay!=null &&
            (MinecraftForge.EVENT_BUS.contains(overlay) || MinecraftForge.EVENT_BUS.contains(child)))) throw new AssertionError();
        System.out.println("PASS " + args[0]);
    }
}
