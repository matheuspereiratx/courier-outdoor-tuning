# Courier handoff (Android, Kotlin)

Helps you pick a match threshold for the couriers from your own photos instead of guessing.

Still being filled in. The roadmap below is what I intend to do next.

## Run it

1. The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
2. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Use a physical device; liveness needs a real camera.
5. Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Before you use this for real

- [ ] Get consent and write down how long you keep each courier's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Outdoor light and moving vehicles are the norm. Use a longer cooldown so one slow capture does not count as three attempts.

## Credits

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
