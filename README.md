# Greedy Cat Assistant — Android starter project

This is an Android Studio **source project**, not a precompiled APK.

## Included
- Floating overlay panel (requires Android's “Display over other apps” permission).
- Manual outcome recording for eight options.
- Local history and frequency summary, plus undo and clear.
- The overlay displays the historical summary when tapped.

## Important limitations
- This starter does **not** capture the game screen or read results automatically.
- It does not access the game's server, game memory, or hidden outcome data.
- Historical frequency is descriptive only. If the game uses server-side randomness, it cannot identify the next result or guarantee a winning choice.
- The eight option labels are placeholders. Replace them with the exact labels from your game before use.

## Build
1. Install Android Studio on a computer.
2. Open this folder as a project.
3. Allow Gradle to sync (Android Gradle Plugin 8.7.3, Kotlin 2.0.21).
4. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Install the generated APK on your Android phone.
6. Open the app, enable “Display over other apps”, then tap “Enable floating overlay”.

## Next step for true screen analysis
To add automatic reading, the exact game screen/result layout must be examined first. A later version can use Android MediaProjection (with your explicit screen-capture consent) and on-device OCR/image matching. OCR can read visible labels/results, but cannot reveal a hidden future server outcome.
