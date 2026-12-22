# ValidAttack

![Forge](https://img.shields.io/badge/Forge-1.18.2-orange)
![License](https://img.shields.io/badge/License-MIT-green)
![纯客户端](https://img.shields.io/badge/Side-Client--Only-blue)

**ValidAttack** is a lightweight Minecraft combat assist mod (Minecraft 1.18.2, Forge 40.3.0) that features several configurations around the "valid attack" function, allowing players to more easily launch attacks adapted to Minecraft combat updates. Hopefully, this will protect your mouse and hands. Thank you.

---

## Features

### 1. Intercept Incomplete Charge Clicks

> On by Default

When the attack cooldown is not full, **instantly cancel your attack action**. An attack will only be launched when the charge bar reaches 100%.

### 2. Hold Attack

> On by Default

**Hold down** the attack button (left click), and the mod will automatically launch an attack the instant the charge bar is full. No need for repeated taps; simply hold to unleash fully charged attacks at the highest frequency.

### 3. Validity Check

> Off by Default

Used in conjunction with **Hold Attack**. When enabled, an attack will only be launched when the crosshair is pointed at a valid target.

- When used alone: Checks for single entities along the crosshair path.
- When used with aim assist: Checks for valid targets within the entire cone scan area.

### 4. Simpler Attack Logic

> Off by default

Simulates larger-range normal attacks found in some games.

Scans for the nearest living target within a **120° cone area** in front of the player. No precise aiming is required; the module automatically selects the nearest target within the cone to attack. Its maximum check distance depends on the player's actual attack distance (Forge's `ATTACK_RANGE` attribute, 3.0 blocks by default, plus the vanilla creative-mode bonus).

### 5. Aim Assist Blacklist

> Off by default

Add entity registry IDs (e.g. `minecraft:villager`, `minecraft:iron_golem`) to the config, and aim assist will **skip** these entities and not auto-attack them.
Useful for protecting villagers, your own pets, or other entities you don't want to accidentally hit.

---

## Configuration

All options can be changed from the in-game config screen (**Mods → ValidAttack → Config**), or by editing `config/valid_attack-client.toml` directly. Minecraft 1.18.2 / Forge has no built-in config UI, so this mod provides a small custom screen:

- The four boolean options are shown as buttons; click a button to toggle it between `ON` and `OFF`.
- The aim assist blacklist is edited in a text box as a comma-separated list of entity registry IDs (e.g. `minecraft:villager, minecraft:iron_golem`).
- **Done** writes the changes back to the `ForgeConfigSpec` and saves `valid_attack-client.toml` (changes take effect immediately); **Cancel** closes the screen without applying changes.

> Note: Forge's list config validation does not allow an empty list. If you clear the blacklist and save, the default entries are restored on the next game launch.

### Intercept Incomplete Charge Click
```toml
interceptClick = true
```

### Auto Attack with Hold
```toml
autoAttackHold = true
```

### Attack Only When Target Required
```toml
requireTarget = false
```

### Aim Assist
```toml
aimAssist = false
```

### Aim Assist Blacklist (entity ID list)
```toml
aimAssistBlacklist = ["minecraft:villager", "minecraft:iron_golem"]
```

---

## Building

Requires Java 17 (or newer JDK with the Java 17 toolchain available). Run:

```bat
gradlew.bat clean build
```

The mod jar is written to `build/libs/valid_attack-0.0.3-1.18.2.jar`.
