## 2.0.1

### Added

- Added Minecraft 26.4 on Fabric and NeoForge. On Fabric it needs Fabric Loader `0.20.1` or newer, and
  on NeoForge it needs NeoForge `26.4.0.0-beta` or newer.
- Added Cloth Config as a second way to open the settings, next to YetAnotherConfigLib. Either one is
  enough, from Mod Menu on Fabric and from NeoForge's mod list. With both installed, the settings open in
  YetAnotherConfigLib. If that one cannot open the settings, for example a build made for another
  Minecraft version, Cloth Config opens them instead. Cloth Config also brings the settings screen to
  Minecraft 1.19 through 1.20.1, where YetAnotherConfigLib is not available.

### Fixed

- Fixed the 26.1 NeoForge build loading on Minecraft 26.4, where NeoForge moved the class that holds the
  update badge. The badge stayed empty there, and saving the settings could crash the game. The 26.1
  builds now stop at 26.3, and a later move like this only costs the update badge.
