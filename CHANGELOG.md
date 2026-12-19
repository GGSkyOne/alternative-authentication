# Changelog

All notable changes to this project will be documented in this file.

---

## [1.5.4] - 2026-12-19

- Updated to support Minecraft 26.4.X.
- Bumped to 1.5.4.

---

## [1.5.3] - 2026-12-14

- Removed `Fabric-API` as dependecy (not using at all).
- Added `disableChatValidation`: "No Chat Reports" is now completely optional. This prevents third-party auth users from being kicked due to invalid profile key signatures, allowing them to join and chat normally without extra mods (READ DESCRIPTION).
- Bumped to 1.5.3.

### Note:
- Delete the config file when update or rename it.

---

## [1.5.0] - 2026-12-12

- Updated to support Minecraft 26.4.
- Updated Java compilation target to Java 25.
- Bumped to 1.5.0.

---

## [1.4.0] - 2026-10-01

- Updated to support Minecraft 26.3.
- Updated Java compilation target to Java 25.
- Bumped to 1.4.0.

---

## [1.3.0] - 2026-03-28

- Updated to support 26.1
- Added new `preventFallbackIfPlayerExists` option.
- Added config version system and reworked config related stuff.
- Added more detailed debug logs.
- Internal refactors and improvements.
- Bumped to 1.3.0.

--- 

## [1.2.0] - 2025-12-29

- Updated to support 1.21.5-1.21.11.
- Fixed whitelist functionality that was broken since 1.21.5.
- Fixed checking authentication functionality that was broken since 1.21.9.
- Internal refactors and performance improvements.
- Bumped to 1.2.0

---

## [1.1.1] - 2025-02-19

- `property_url` functionality has been returned since its absence broke skins for Ely.by players.
- Bumped to 1.1.1

---

## [1.1.0] - 2025-02-19

- Backported to support 1.14-1.21.4
- Internal refactors and performance improvements
- Bumped to 1.1.0

---
 
## [1.0.0] - 2024-09-26

- Initial release.