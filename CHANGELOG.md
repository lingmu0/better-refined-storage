# Changelog

## 0.4.13

- Abbreviate storage counts from K through Qi, keep the count inside its slot, and show the exact total on hover.
- Exclude Refined Storage, AE2 storage and pattern terminals, Beyond Dimensions, and other recognized terminal GUIs from the sidebar by default.
- Support additional exclusions via the client's `guiBlacklist` setting. Use the host screen's normal Shift behavior in excluded GUIs.
- Update the network protocol for the new menu slot layout. Update both client and server together.

## 0.4.12

- Add optional JEI GUI-area integration so its ingredient list avoids the visible Refined Storage sidebar.
- Compile against JEI 15.75.0 for Forge 1.20.1 and JEI 19.76.1 for NeoForge 1.21.1; JEI remains optional at runtime.

## 0.4.11

- Rename the user-facing project to Better Refined Storage to make the primary Refined Storage integration clear.
- Remove Integrated Terminals / Sophisticated Storage compatibility; Refined Storage is now the sole storage integration.
- Update English search, network, tooltip, and key-category labels to say Refined Storage.

## 0.4.10

- Hide the sidebar count label when the stored amount is exactly one, matching vanilla inventory behavior.
- Preserve count labels for larger amounts and K/M/B abbreviations. Keep durability bars and other vanilla item decorations.
- Format abbreviated counts consistently across system locales.
- Include the fixes for item counts being obscured by item models and for overflowing search hints (truncated with `...`).
- Support Minecraft 1.20.1 / Forge with Refined Storage 1.12.x, and Minecraft 1.21.1 / NeoForge with Refined Storage 2.x.

## Earlier fixes

- Support bound wireless grids and creative wireless grids carried in the inventory or optional Curios slots.
- Restore Refined Storage network discovery and server-authorized sidebar interaction.
- Exclude Refined Storage's own screens from the sidebar.
- Use vanilla-style panels and recessed inventory slots.
- Skip Refined Storage wireless grids during bulk deposits.
