# PokeRemoveIcons

用于 Minecraft 1.12.2 Forge 客户端的 Pixelmon 图标清理模组。这个兼容版适合已移除宝可梦卡牌模块（TCG）的整合包，也支持保留 TCG 的客户端。

[下载客户端 JAR](https://github.com/1Fann/PokeRemoveIcons/releases/latest) · [更新日志](CHANGELOG.md)

## 功能

- 初始化时清除 Pixelmon 界面图标，并注销原有 Wiki 按键监听器。
- 客户端保留 TCG 时，注销卡牌界面的监听器。移除 TCG 后，初始化仍可完成。

## 安装

1. 关闭游戏，打开当前客户端实例的 `mods` 文件夹。
2. 移出旧版 PokeRemoveIcons，放入 Release 中的 `PokeRemoveIcons-1.12.2-1.0-tcg-optional.jar`。
3. 保留 Pixelmon 主模组并重新启动客户端。

## 验证与构建

已在 Java 8 隔离环境中复现旧版缺少 TCG 时的启动异常，并测试修复版在有、无 TCG 时的初始化。完整整合包启动与游戏内显示尚未实测。

仓库提供此次修复的补丁源码和测试夹具。自行构建需准备原版 PokeRemoveIcons 1.0 JAR、JDK 8、JDK 21，以及 ASM 9.9 的 `asm` 和 `asm-tree` 两个 JAR。在仓库根目录运行以下 PowerShell 命令，将示例路径替换为本机实际路径：

```powershell
& 'C:/Java/jdk8/bin/javac.exe' OverlayMatch.java
& 'C:/Java/jdk21/bin/java.exe' -cp 'C:/libs/asm-9.9.jar;C:/libs/asm-tree-9.9.jar' Build.java 'C:/mods/PokeRemoveIcons-1.0.jar' "$PWD/PokeRemoveIcons-1.12.2-1.0-tcg-optional.jar"
```

原模组元数据署名为 LaorouY，制作鸣谢为 Laoto。此版本沿用原模组 ID 和内部版本号 1.0。
