# Rideshare driver check (Android, Kotlin)

_Working notes for a small project. Work in progress. Things move around between releases._

## Where it is at

Works with no signal at the driver app and syncs decision results to your server whenever a connection appears. The use case I had in mind: a driver proves it is really them at the start of a shift, before they can take trips.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- Set `sync.url` in `local.properties`. With it empty the worker does nothing, which is the safe default.
- Delivery is at-least-once. Make your endpoint idempotent on the event id.
- There is no auth header here. Add the one your server expects before you use it for real.
- Drivers will try to let a friend take the shift. Liveness matters more here than the match threshold.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.82 match, 0.60 liveness) are a first guess, not a measurement.

## Next

- [x] Works fully offline
- [ ] Signed payloads
- [ ] Per-row retry counter and dead-letter state
- [ ] Sync status screen
- [ ] Batch posting

## Running it

- **SDK:** The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- **Licence:** You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Plug in an arm64 phone and run the `app` configuration.
- **Try it:** Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## See also

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check.
