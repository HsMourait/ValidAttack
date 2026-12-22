# ValidAttack Fabric 1.19.2

Client-side Fabric build of ValidAttack with charged-click interception, hold-to-attack, target validation, 120-degree aim assist, and an entity blacklist.

## Build

The current Fabric Loom build environment requires Java 25. The target bytecode is Java 17. Run gradlew.bat build; the JAR is written to build/libs/.

Install Mod Menu to open Mods → ValidAttack → Config, or edit config/valid_attack.json directly. 1.19.2 uses a Mixin to intercept the vanilla attack entry point.

