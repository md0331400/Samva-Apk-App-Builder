# Chat Demo — Kotlin + Jetpack Compose

Premium demo chat app, real er moto dekhabe, kintu demo data diye cholbe.
Kono backend, Firebase, WebView nai. Kono real message send hoy na.

Created by Ami Sayem

## Ki ache

- Chat list — search, unread badge, online dot, pinned chat, time
- Chat detail — message bubble, sent / delivered / read tick, date divider (Today / Yesterday), typing indicator, auto demo reply
- Dark / light theme — system theme follow kore
- About dialog — version 1.0, Created by Ami Sayem

## Tech

- Kotlin 2.0.20, Jetpack Compose, Material 3
- MVVM — ek screen er state ek data class / flow e
- Single Activity + Navigation Compose
- minSdk 24, targetSdk 35, compileSdk 35
- No extra library for simple kaj — Compose + Navigation only

## Design direction

Calm, exact, a little warm. Quiet warm-grey neutrals, ekta accent (deep green #1B6B54),
hairline border, 4px spacing grid, solid-colour avatar initials.
No gradient, no glow, no emoji icon, no hype copy.

## App info

- App name: Chat Demo
- Package: `com.amisayem.chatdemo`
- Version: 1.0 (versionCode 1)

## Build — PC te (low RAM hole GitHub Actions use koro)

```bash
./gradlew assembleDebug
# gradlew na thakle Android Studio diye open koro, ba:
# gradle assembleDebug
```

APK paba: `app/build/outputs/apk/debug/app-debug.apk`

GitHub e push korle `.github/workflows/build-apk.yml` automatically debug APK build kore
Artifacts e upload dibe.

## File list

```
settings.gradle.kts
build.gradle.kts
app/build.gradle.kts
app/src/main/AndroidManifest.xml
app/src/main/java/com/amisayem/chatdemo/MainActivity.kt
app/src/main/java/com/amisayem/chatdemo/model/Models.kt
app/src/main/java/com/amisayem/chatdemo/data/DemoData.kt
app/src/main/java/com/amisayem/chatdemo/ui/theme/Theme.kt
app/src/main/java/com/amisayem/chatdemo/ui/components/ChatComponents.kt
app/src/main/java/com/amisayem/chatdemo/ui/chatlist/ChatListScreen.kt
app/src/main/java/com/amisayem/chatdemo/ui/chatdetail/ChatDetailScreen.kt
```

## Note

Eta demo app. Call / video icon, attach, mic — ekhon demo only, tap korle kichu hobe na.
Message likhe send korle demo reply asbe.
