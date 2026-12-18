# Don't Melt My Snowy Builds! (UNOFFICIAL)

Unofficial NeoForge port of Don't Melt My Snowy Builds! by GauntRecluse (MildestToucan), licensed MIT. Original: https://modrinth.com/mod/dmmsb/version/8sg9wMjx . Exact original source: https://github.com/MildestToucan/Dont-Melt-My-Snowy-Builds/tree/cce2ba218ec969188cc90358f589d3c0992afcab . This is not an upstream release. License and credits are inside the JAR.

Choose whether ordinary snow layers and plain ice melt from block-emitted light, independently. By default, snow layers do not light-melt and ordinary ice follows vanilla. In config/no-melt-snowy-builds-neoforge.toml, independent thresholds are 0–15, default 11; strict greater-than and vanilla ice opacity are preserved. Plain ice still follows Minecraft's ordinary melt result and mining behavior. Frosted, packed or blue ice, solid snow blocks and modded variants are outside scope. No additional library is required; the old Fabric configuration and optional settings UI are not imported.

Alpha, Minecraft 1.21.1 only, NeoForge 21.1.268, Java 21. Tested in an isolated integrated test world: actual native melt checks at measured light values and safe save/reopen. The fixture invoked native block ticks directly; natural melt rates, dedicated servers and multiplayer were not tested. Back up valuable worlds before trying an alpha.

## AI assistance

AI tools assisted with the compatibility port and release documentation.
