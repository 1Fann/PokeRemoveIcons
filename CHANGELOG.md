# 更新日志

## 1.0 TCG 可选兼容版

- 修复已删除 TCG 的客户端初始化时抛出 `NoClassDefFoundError: com/pixelmonmod/tcg/gui/GuiTCGOverlay` 的问题。
- 按监听器的实际类型及父类识别 TCG 界面，兼容保留卡牌内容的客户端。
- 通过 Java 8 隔离初始化测试，涵盖两种客户端配置。
