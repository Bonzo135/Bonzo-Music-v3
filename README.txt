BONZO MUSIC PLAYER 1.3.0 — MINECRAFT 26.3
Target: Fabric 26.3, Java 25.

KEYBIND
- O opens the Bonzo Music screen. This first 26.3 build uses O as a fixed keybind.
- In the screen, search a song/artist to open YouTube search in your default browser.
- Previous / Play-Pause / Next send operating-system media-key commands to the active player.
- The screen does not pause Minecraft.

IMPORTANT
- Playback is external: your browser plays the song, not Minecraft.
- YouTube may require you to select a result and press Play yourself.
- Media keys depend on your OS/browser and whichever media app is active.
- The code does not download, rip, or extract YouTube audio.

BUILD
1. Install JDK 25.
2. Open this folder in IntelliJ IDEA as a Gradle project, or run `gradle build` with Gradle 9.6.0.
3. The output JAR will be in build/libs/Bonzo-Music-Player-26.3-1.3.0.jar.

Not compiled/verified yet. The port was done without access to Fabric Maven.
Easiest way to get the jar: push this folder to a GitHub repo; the included
workflow (.github/workflows/build.yml) builds it and uploads the jar as an artifact.
If it fails on a renamed method, the error line tells you exactly what to change.
