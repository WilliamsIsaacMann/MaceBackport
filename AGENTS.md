# Agent rules for MaceBackport

## Project notes
- Repo: https://github.com/WilliamsIsaacMann/MaceBackport - local tree `MaceBackport/`, two variants: `1.20.1-forge`, `1.20.1-fabric`.
- CurseForge project id **1782887** (Mace Backport, slug macebackport, author Noobyboom).
- Mod id: `macebackport`, package: `com.spearmacebackport`, version 2.0.0.
- Java 17, official mappings for both variants.
- Forge 47.x (1.20.1-forge), Fabric 0.16.x + Fabric API (1.20.1-fabric).
- CI: `.github/workflows/build.yml` builds both variants; artifacts named `macebackport-build-<variant>`.

## Build gotchas
- Forge `archivesName` must be set to `macebackport-1.20.1-forge` (not alwayssprint).
- Fabric uses `fabric-loom` 1.6.12 (not fabric-loom-remap 1.17-SNAPSHOT) with gradle 8.7.
- Fabric uses official Mojang mappings (`loom.officialMojangMappings()`), not Yarn.
- Forge ModItems uses DeferredRegister; Fabric ModItems uses Registry.register directly.
- `CreativeModeTabs.MISC` does not exist in 1.20.1; use `TOOLS_AND_UTILITIES`.
- Sound events `MACE_SMASH` and `WIND_CHARGE_THROW` are 1.21+; use `PLAYER_ATTACK_KNOCKBACK` and `ARROW_SHOOT` for 1.20.1.
- Particle type `GUST` is 1.21+; use `POOF` for 1.20.1.
- Fabric CombatHandler is simplified (no Forge events); full combat logic only on Forge for now.

## Upload
- CurseForge legacy token at `~/.config/curseforge/legacy_api_token`.
- Upload: `curl -H "X-Api-Token: $TOKEN" -F "metadata=$METADATA" -F "file=@jar" https://minecraft.curseforge.com/api/projects/1782887/upload-file`
- Metadata must be passed as inline JSON string (not file).
- Game version IDs: MC 1.20.1=9990, Forge=7498, Fabric=7499, Java 17=8326, Client=9638, Server=9639.
