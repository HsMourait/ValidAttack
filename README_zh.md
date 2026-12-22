# ValidAttack Fabric 1.21.1

ValidAttack 的 Fabric 客户端版本，支持拦截未满蓄力攻击、按住自动攻击、有效目标检查、120°瞄准辅助和实体黑名单。

## 构建

当前 Fabric Loom 构建环境需要 Java 25，目标版本的字节码为 Java 21。运行 gradlew.bat build，产物位于 build/libs/。

安装 Mod Menu 后可从 Mods → ValidAttack → Config 打开配置界面，也可以直接编辑游戏目录中的 config/valid_attack.json。其他版本使用 Fabric API 的 ClientPreAttackCallback。

