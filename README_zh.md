# ValidAttack

![Forge](https://img.shields.io/badge/Forge-1.20.1-orange)
![License](https://img.shields.io/badge/License-MIT-green)
![纯客户端](https://img.shields.io/badge/Side-Client--Only-blue)

**ValidAttack** 是一个轻量的 Minecraft 战斗辅助模组，围绕"有效攻击"这个功能作出了数个配置，使玩家可以更省心的发起适配MC战斗更新后的攻击。希望这可以保护您的鼠标和手。感谢您。

> 适用于 Minecraft **1.20.1** + **MinecraftForge 47.x**（基于 Forge 47.4.0 构建，Java 17）。纯客户端模组，只需在客户端安装。

---

## 功能

### 1. 拦截未满蓄力点击
> 默认开启

当攻击冷却未满时，**直接取消攻击操作**。只有蓄力条达到 100% 才会发出攻击。

### 2. 按住攻击
> 默认开启

**长按**攻击键（左键），模组会自动在每次蓄力条满的瞬间发起攻击。无需反复连点，只要按住就能以最高频率打出满蓄力攻击。

### 3. 有效性检查
> 默认关闭

与**按住攻击**配合使用。开启后，只有当准星指向一个有效的目标时才会发动攻击。

- 单独使用时：检查准星路径上的单个实体。
- 配合瞄准辅助时：检查整个锥形扫描范围内是否有有效目标。

### 4. 更简单的攻击逻辑
> 默认关闭

模拟了一些游戏中更大范围的普通攻击。
在玩家面前 **120°的锥形区域**内扫描最近的活体目标。无需精确对准，模组会自动选择锥形范围内距离最近的目标发起攻击。其最大检查距离与玩家实际的攻击距离有关（即玩家的实体交互/攻击距离，生存模式默认 3.0 格；创造模式下 Forge 会额外 +3 格）。

### 5. 瞄准辅助黑名单
> 默认关闭（仅在开启瞄准辅助时生效）

在配置中添加实体的注册 ID（例如 `minecraft:villager`、`minecraft:iron_golem`），瞄准辅助会**跳过**这些实体，不会自动攻击它们。
可以用于保护村民、己方宠物等不想误伤的单位。

---

## 配置

所有功能均可通过游戏内配置界面实时开关，也可以直接编辑 `config/valid_attack-client.toml`。

### 游戏内配置界面

1.20.1 的 Forge 没有内置配置界面，因此 ValidAttack 自带了一个轻量配置界面：

- 打开方式：**ESC → Mods → ValidAttack → Config**。
- 4 个开关项均为可点击按钮，点击即可在 `ON` / `OFF` 之间切换。
- `瞄准辅助黑名单` 是一个文本框：按逗号分隔填写实体注册 ID（也兼容中文逗号和空白分隔），例如 `minecraft:villager, minecraft:iron_golem`。
- 将鼠标悬停在选项上可查看该选项的提示说明。
- 点击 **完成（Done）** 会将修改后的值写回 `valid_attack-client.toml` 并关闭界面；点击 **取消（Cancel）** 或按 **ESC** 会关闭界面且不保存本次修改。

### 配置文件

`config/valid_attack-client.toml`（首次启动时生成）：

```toml
# Cancel attack clicks when the attack strength bar is not full.
interceptClick = true

# Auto-attack while holding down the attack key and the strength bar is full.
autoAttackHold = true

# Only attack when there is a valid living entity target (used by aim assist or crosshair).
requireTarget = false

# Scan a 120° cone in front of the player and attack the nearest entity.
aimAssist = false

# Entity IDs that aim assist will ignore (e.g. minecraft:villager).
aimAssistBlacklist = ["minecraft:villager", "minecraft:iron_golem"]
```

> 注意：黑名单使用 Forge 的 `defineList` 声明，该类型不允许空列表——如果保存的黑名单为空（`aimAssistBlacklist = []`），Forge 在加载配置时会将其修正回默认值。此行为与 1.21.1 NeoForge 版本一致。

---

## 构建与开发

环境要求：JDK 17（Gradle 会自动通过 toolchain 选用）以及仓库自带的 Gradle Wrapper（Gradle 9.5.1）。

```bat
gradlew.bat build
```

- 产物：`build/libs/valid_attack-0.0.3-1.20.1.jar`（Java 17，class major version 61）。
- `gradlew.bat runClient` 可启动开发环境客户端。
- 模组元数据位于 `src/main/templates/META-INF/mods.toml`，其中的 `${...}` 占位符由 `generateModMetadata` 任务展开。

## 说明

- **纯客户端**：`mods.toml` 中声明了 `clientSideOnly=true`，专用服务端会跳过本模组，且连接未安装本模组的服务器时不会触发版本不匹配。
- 模组不包含第三方依赖，也不会发送任何自定义网络包。
