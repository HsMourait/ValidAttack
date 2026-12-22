# ValidAttack

![Forge](https://img.shields.io/badge/Forge-1.20.1-orange)
![License](https://img.shields.io/badge/License-MIT-green)
![Side](https://img.shields.io/badge/Side-Client--Only-blue)

**ValidAttack** is a lightweight Minecraft combat assist mod that features several configurations around the "valid attack" function, allowing players to more easily launch attacks adapted to Minecraft combat updates. Hopefully, this will protect your mouse and hands. Thank you.

> Minecraft **1.20.1** + **MinecraftForge 47.x** (built against Forge 47.4.0, Java 17). Pure client-side mod — you only need to install it on the client.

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

Scans for the nearest living target within a **120° cone area** in front of the player. No precise aiming is required; the module automatically selects the nearest target within the cone to attack. Its maximum check distance depends on the player's actual attack distance (the player's entity reach, 3.0 blocks by default in survival; Forge adds +3 in creative mode).

### 5. Aim Assist Blacklist

> Off by default (applies only while aim assist is enabled)

Add entity registry IDs (e.g. `minecraft:villager`, `minecraft:iron_golem`) to the config, and aim assist will **skip** these entities and not auto-attack them.
Useful for protecting villagers, your own pets, or other entities you don't want to accidentally hit.

---

## Configuration

All functions can be toggled in real time from the in-game configuration screen, or by directly editing `config/valid_attack-client.toml`.

### In-game configuration screen

1.20.1 Forge has no built-in configuration UI, so ValidAttack ships its own lightweight screen:

- Open **ESC → Mods → ValidAttack → Config**.
- The four on/off options are clickable buttons; click one to flip it between `ON` and `OFF`.
- `Aim Assist Blacklist` is a text box: enter entity registry IDs separated by commas (full-width commas or whitespace also work), e.g. `minecraft:villager, minecraft:iron_golem`.
- Hover an option to see its tooltip.
- **Done** writes the edited values back to `valid_attack-client.toml` and closes the screen; **Cancel** or **ESC** closes the screen without applying your edits.

### Config file

`config/valid_attack-client.toml` (generated on first launch):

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

> Note: the blacklist is declared with Forge's `defineList`, which does not allow an empty list — if the saved blacklist is empty (`aimAssistBlacklist = []`), Forge corrects it back to the default entries when loading the config. This matches the 1.21.1 NeoForge build.

---

## Building and development

Requirements: JDK 17 (resolved automatically as a Gradle toolchain) and the bundled Gradle wrapper (Gradle 9.5.1).

```bat
gradlew.bat build
```

- Output jar: `build/libs/valid_attack-0.0.3-1.20.1.jar` (Java 17, class major version 61).
- `gradlew.bat runClient` launches a development client.
- Mod metadata lives in `src/main/templates/META-INF/mods.toml`; its `${...}` placeholders are expanded by the `generateModMetadata` task.

## Notes

- **Pure client-side**: declares `clientSideOnly=true` in `mods.toml`, so dedicated servers skip it and servers without the mod do not trigger a version mismatch.
- The mod has no third-party dependencies and does not send any custom network packets.
