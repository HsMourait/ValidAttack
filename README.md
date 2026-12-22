# ValidAttack

ValidAttack 的多版本源码统一维护在同一个 Git 仓库中。每个 Minecraft 版本和加载器对应一个分支，分支根目录就是可以直接构建的工程。

## 分支矩阵

| Minecraft | 加载器 | 分支 |
|---|---|---|
| 1.18.2 | Forge | [mc-1.18.2-forge](../../tree/mc-1.18.2-forge) |
| 1.18.2 | Fabric | [mc-1.18.2-fabric](../../tree/mc-1.18.2-fabric) |
| 1.19.2 | Forge | [mc-1.19.2-forge](../../tree/mc-1.19.2-forge) |
| 1.19.2 | Fabric | [mc-1.19.2-fabric](../../tree/mc-1.19.2-fabric) |
| 1.20.1 | Forge | [mc-1.20.1-forge](../../tree/mc-1.20.1-forge) |
| 1.20.1 | Fabric | [mc-1.20.1-fabric](../../tree/mc-1.20.1-fabric) |
| 1.21.1 | NeoForge | [mc-1.21.1-neoforge](../../tree/mc-1.21.1-neoforge) |
| 1.21.1 | Fabric | [mc-1.21.1-fabric](../../tree/mc-1.21.1-fabric) |
| 26.1.2 | NeoForge | [mc-26.1.2-neoforge](../../tree/mc-26.1.2-neoforge) |
| 26.1.2 | Fabric | [mc-26.1.2-fabric](../../tree/mc-26.1.2-fabric) |

## 构建

切换到目标分支后，在仓库根目录执行该分支自带的 `gradlew.bat build`。构建产物位于 `build/libs/`。

Fabric 分支包含游戏内配置界面。安装 Mod Menu 后，可以从 Mods 页面打开 ValidAttack 的配置界面，也可以直接编辑 `config/valid_attack.json`。

## 仓库约定

`main` 只保存版本索引、迁移文档和公共说明。具体版本的源码位于对应分支根目录。迁移前的远程仓库内容保留在 `backup/pre-unified-branches` 分支。

详细的 Fabric 移植说明见 [`docs/README_FABRIC.md`](docs/README_FABRIC.md)，评估记录见 [`docs/FABRIC_PORT_ASSESSMENT.md`](docs/FABRIC_PORT_ASSESSMENT.md)。
