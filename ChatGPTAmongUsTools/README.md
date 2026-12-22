# ChatGPT Among Us Tools — Local Overlay Scaffold

This folder is a starter Unity package for a **local-only diagnostic overlay**.

## Included
- FPS display.
- Unity version display.
- Toggle visibility with F8 in a Unity test project.

## Important limitations
- This is not an Among Us APK or a ready-to-install mod.
- The current repository does not contain a complete, verified Unity project or a supported Android mod-loader integration.
- The overlay does not read or change player roles, reveal hidden players, revive players, alter chat, change movement, or send network messages.
- Do not inject this package into the live game or use it to affect public matches.

## Preview in a Unity test project
1. Import this folder as a local Unity package, or copy `Runtime/ChatGPTDebugOverlay.cs` into a Unity project's Assets folder.
2. Create an empty GameObject.
3. Add the `ChatGPTDebugOverlay` component.
4. Enter Play mode and press F8 to hide/show the panel.

This preview is for a Unity test project only. It does not establish compatibility with Among Us 2026.12.1 or Android.

## Next engineering requirement
A genuine Among Us mod needs a verified, legally usable project structure and a compatible modding approach. Innersloth's policy requires the relevant mod registration for gameplay changes and prohibits hacks. See:
- https://www.innersloth.com/among-us-mod-policy/
- https://github.com/Innersloth-LLC/AmongUsModdingInformation

## Disclaimer
This project is not affiliated with Among Us or Innersloth LLC. Among Us and related materials are property of Innersloth LLC. This scaffold contains no copy of the game.
