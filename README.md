# Team Colors

Team Colors lets players change their Minecraft name color with a command. Choose from all 16 vanilla text colors, or open the clickable color list to preview them in chat.

## Getting started

Run `/color` to see the palette. Clicking a color fills in the command for you. Press Enter to apply it, or type a command directly, such as `/color aqua`.

## Commands

| Command | What it does |
| --- | --- |
| `/color` | Show the clickable list of available colors in chat. |
| `/color <color>` | Set your own name color. |
| `/color set <color>` | Set your own name color using the explicit `set` form. |
| `/color reset` | Clear your Team Colors assignment. |

## Available colors

| Color | Command value | Color | Command value |
| --- | --- | --- | --- |
| Black | `black` | Dark Gray | `dark_gray` |
| Dark Blue | `dark_blue` | Blue | `blue` |
| Dark Green | `dark_green` | Green | `green` |
| Dark Aqua | `dark_aqua` | Aqua | `aqua` |
| Dark Red | `dark_red` | Red | `red` |
| Dark Purple | `dark_purple` | Light Purple | `light_purple` |
| Gold | `gold` | Yellow | `yellow` |
| Gray | `gray` | White | `white` |

## Permissions

Operators at level 2 or higher can use `/color` by default. With a compatible Fabric permissions provider, grant `customcolors:use` to the players or groups you want to have access. The same permission covers listing, setting, and resetting colors.

## Scoreboard compatibility

Team Colors uses vanilla scoreboard teams named `dc_<color>`. Choosing a color moves the player from their current scoreboard team into the selected color team. Resetting removes the color team assignment and leaves the player without a team. Keep this behavior in mind if your server uses scoreboard teams for factions, minigames, or other team-based features.

## Installation

Install the mod and Fabric API in your Fabric server’s `mods` folder or in your Fabric profile for singleplayer.

- Minecraft Java Edition 26.3
- Java 25
- Fabric Loader 0.20.1 or later
- Fabric API 0.166.2 or later for Minecraft 26.3

## License

CC0-1.0
