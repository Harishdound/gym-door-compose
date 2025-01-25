# gym-door-compose

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

## What's new

**0.1.0** — first cut

- Jetpack Compose UI
- Single ViewModel holding one state
- Photo picker input
- State you can unit test

**Unreleased** — planned

- Navigation to a history screen
- Dark theme tuned for the front turnstile
- Animated result states
- Screenshot tests

## About

A small Compose app that walks a member through pick, check and result, with the state held in one ViewModel. Members look at the tablet on the turnstile and the gate opens on a match.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

## Getting started

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## Links

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
