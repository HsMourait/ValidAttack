# ValidAttack Fabric 版本

已为以下版本建立独立 Fabric 工程并通过 `gradlew.bat build`：

- `1.18.2-Fabric`
- `1.19.2-Fabric`
- `1.20.1-Fabric`
- `1.21.1-Fabric`
- `26.1.2-Fabric`

Fabric 版本使用 `config/valid_attack.json` 保存配置。1.18.2 和 1.19.2 的 Fabric API 没有 `ClientPreAttackCallback`，所以这两个版本使用 Mixin 拦截原版攻击入口。1.20.1、1.21.1 和 26.1.2 使用 Fabric API 的 `ClientPreAttackCallback`。

Fabric 版本没有复用 NeoForge 的 `ModConfigSpec`，改为 JSON 配置，并提供了原生配置界面。安装 Mod Menu 后，可以在 Mods → ValidAttack → Config 打开界面。没有安装 Mod Menu 时仍可直接编辑 JSON 文件。攻击拦截、按住自动攻击、目标检查、120°瞄准辅助和黑名单逻辑均已保留。