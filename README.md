# AE2 QOL Extras

A Minecraft 1.12.2 addon for [AE2 Unofficial Extended Life](https://github.com/AE2-UEL/Applied-Energistics-2) that brings over QOL features, a lot from other AE2 versions and addons.

## Features

### Expanded Processing Pattern Terminal tweaks

Adds the ability to encode crafting patterns in the Expanded Processing Pattern Terminal, with compatibility with AE2 Fluid Crafting Rework. If you get any issues with the Expanded Processing Pattern Terminal, make an issue here before going to any other mods. There is also an option in the config to disable it.

### Spatial Link Chamber and Spatial Network Relay

Ported from the GTNH fork of AE2.

- **Spatial Link Chamber:** put a spatial storage cell in it to link it to the chamber's network. The chamber uses one channel. Use the big Dive in button to enter. Shift + right-click with empty hands does the same.
- **Spatial Network Relay:** place it inside a spatial cell. While its in a connected spatial link chamber, the relay connects to the chamber's network, giving the cell access to 31 channels, no need for a quantum link.
- **Matrix Frame:** the walls around a spatial cell can now be built against. Sneak + right click on one with an empty hand to return to the Spatial Link Chamber holding the cell.

- Make sure your network outside is chunkloaded and has power or you will not be able to get out! Also, if using the network relay, chunkload the inside of the cell so that your channels don't disconnect when you leave! If you forget and get stuck, there is this little cool command called `/forge setdimension [username] 0`.

![example](examples/spatiallinkchamber.png "Take a look at the Spatial Link Chamber")
![example](examples/spatialnetworkrelay.png "This is the Spatial Network Relay on, inside a Spatial Link Chamber")

### ME Active Formation Plane

Ported from [ExtendedAE](https://github.com/GlodBlock/ExtendedAE).

A formation plane that works like an export bus, no need for a subnet anymore.

Here is an example of constantly placing iron ore from the main net using vanilla AE2UEL vs the Active Formation Plane!
![example](examples/activeformationplane.png "Old vs New!")

### Magnetic Chamber

Based on the Crystal Resonance Generator from newer versions of AE2. Generates 20 AE/t for the network. Only one per network generates power, any extras do nothing (networks connected by a quartz fiber can still only have 1 magnetic chamber).

## Dependencies

- [AE2 Unofficial Extended Life](https://github.com/AE2-UEL)- v0.56.7
- Requires MixinBooter

### Optional Dependencies

- [AE2 Fluid Crafting Unofficial](https://github.com/Circulate233/AE2FluidCraft-Rework-Unofficial) - v2.7.10

### Other Version Compatibility

- I have tested the mod with AE2UEL v0.56.5 and did not find any issues besides that the Expanded Processing Pattern Terminal tweaks just does not work. I didnt experience any crashes, but disable the config setting just to be safe.

- If you are using AE2 Fluid Crafting Rework v2.6.6-r, set `expandedPatternTerminalTweaks=false` or it will cause a crash when importing a crafting recipe from jei in to the terminal.

- I do not plan on supporting these versions, but will keep this section updated as I know a lot of modpacks prefer v0.56.5 due to bugs with v0.56.7. Hopefully a new AE2UEL fork comes soon!

## Credits

- The Spatial Link Chamber and Spatial Network Relay were designed and originally written by [kuba6000](https://github.com/kuba6000) for [GTNewHorizons/Applied-Energistics-2-Unofficial#1035](https://github.com/GTNewHorizons/Applied-Energistics-2-Unofficial/pull/1035). It is licensed under LGPL-3.0.
- The ME Active Formation Plane was designed and originally written by [GlodBlock](https://github.com/GlodBlock) for [ExtendedAE](https://github.com/GlodBlock/ExtendedAE), which is licensed under LGPL-3.0.
- [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2) and its [GTNH fork](https://github.com/GTNewHorizons/Applied-Energistics-2-Unofficial) are licensed under LGPL-3.0. The Magnetic Chamber texture is derivative of AE2's energy cell texture.
- Part of the Spatial Network Relay textures are from [AE2 Stuff Unofficial](https://github.com/AE2-UEL/ae2stuff). It is licensed under MIT.

## Development Notes

Parts of the code were written with the help of an AI assistant.
