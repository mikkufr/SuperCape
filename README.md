# Super Cape (Fabric, Minecraft 26.3)

* Craft (or /give) the **Red Cape** - it goes in the chestplate slot, like an elytra.
* Jump, then **double tap SPACE in the air** to start flying.
* W/S forward/back, A/D strafe, SPACE up, SHIFT down, CTRL boost, no keys = hover.
* Land on the ground to stop. Never breaks, never burns, no rockets.

Recipe: phantom membrane x2 + red wool x6  (M R M / R R R / R _ R)

Build: install JDK 25, copy the gradle wrapper from the Fabric template
(or `gradle wrapper --gradle-version 9.5.1`), then `./gradlew build`.
The jar is in build/libs/.

## No-install build (GitHub)
Upload this whole folder to a new GitHub repo (keep the .github folder), open the
Actions tab, wait for "build" to finish, download the "supercape-jar" artifact.
