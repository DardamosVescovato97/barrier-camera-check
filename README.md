# Camera gate for the barrier kiosk

## The problem

Residents confirm themselves at a barrier kiosk when plate reading alone is not enough. A kiosk in a driveway means headlights and rain on the lens. Shield the camera and add a light.

## What this does

Watches the live camera at the barrier kiosk and reports one decision per resident per cooldown window.

A CameraX `ImageAnalysis` analyzer throttles frames, converts each with `CameraFrameUtils.fromImageProxy`, and runs `FaceGallery.identify` on the engine worker with liveness on. A per-person cooldown stops one person triggering a stream of decisions.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

## Try it

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## FAQ

**Why check a face if you read plates?**
Plates tell you which car, not which person. This is the second factor for the cases where that matters.

**Why does it sometimes take two seconds?**
The frame gap, engine time and the liveness check add up. Raise the gap if the phone gets warm.

## More from FaceOnLive

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check. More on-device and server SDKs are at https://solutions.faceonlive.si.
