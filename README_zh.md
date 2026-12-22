# ValidAttack

![Forge](https://img.shields.io/badge/Forge-1.18.2-orange)
![License](https://img.shields.io/badge/License-MIT-green)
![纯客户端](https://img.shields.io/badge/Side-Client--Only-blue)

**ValidAttack** 是一个轻量的 Minecraft 战斗辅助模组（Minecraft 1.18.2 / Forge 40.3.0），围绕"有效攻击"这个功能作出了数个配置，使玩家可以更省心的发起适配MC战斗更新后的攻击。希望这可以保护您的鼠标和手。感谢您。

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
在玩家面前 **120°的锥形区域**内扫描最近的活体目标。无需精确对准，模组会自动选择锥形范围内距离最近的目标发起攻击。其最大检查距离与玩家实际的攻击距离有关（Forge 的 `ATTACK_RANGE` 属性，默认 3.0 格，创造模式另加原版加成）。

### 5. 瞄准辅助黑名单
> 默认关闭

在配置中添加实体的注册 ID（例如 `minecraft:villager`、`minecraft:iron_golem`），瞄准辅助会**跳过**这些实体，不会自动攻击它们。
可以用于保护村民、己方宠物等不想误伤的单位。

---

## 配置

所有功能均可通过游戏内配置界面（**Mods → ValidAttack → Config**）调整，也可以直接编辑 `config/valid_attack-client.toml`。Minecraft 1.18.2 Forge 没有内置配置界面，因此本模组提供了一个简洁的自定义界面：

- 四个布尔项以按钮形式展示，点击按钮即可在「开（ON）/ 关（OFF）」之间切换；
- 瞄准辅助黑名单通过文本框编辑，多个实体注册 ID 用英文逗号分隔（例如 `minecraft:villager, minecraft:iron_golem`）；
- 点击 **Done（完成）** 会把修改写回 `ForgeConfigSpec` 并保存 `valid_attack-client.toml`，修改立即生效；点击 **Cancel（取消）** 则放弃修改并关闭界面。

> 注意：Forge 的列表配置校验不允许空列表；若清空黑名单后保存，下次启动游戏时会恢复为默认条目。

### 拦截未满蓄力点击
```toml
interceptClick = true
```

### 按住自动攻击
```toml
autoAttackHold = true
```

### 需要目标才攻击
```toml
requireTarget = false
```

### 更简单的逻辑
```toml
aimAssist = false
```

### 瞄准辅助黑名单（实体 ID 列表）
```toml
aimAssistBlacklist = ["minecraft:villager", "minecraft:iron_golem"]
```

---

## 构建

需要 Java 17（或安装了 Java 17 toolchain 的更新版本 JDK），执行：

```bat
gradlew.bat clean build
```

产物位于 `build/libs/valid_attack-0.0.3-1.18.2.jar`。
