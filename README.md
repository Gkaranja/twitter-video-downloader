# X (Twitter) Video Downloader - Complete Android App

<div align="center">

## 🎥 Download X/Twitter Videos Instantly

A beautiful, modern Android app built with Jetpack Compose and Material Design 3

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen.svg)](https://developer.android.com/jetpack/compose)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

</div>

---

## ✨ Features

### 🎨 Beautiful UI
- **Modern Material Design 3** interface
- **Animated gradients** and smooth transitions
- **Dark & Light themes** with toggle
- **Theme persistence** - your choice is saved
- Responsive design with adaptive layouts

### 🔄 Powerful Downloads
- **Background downloads** - works when app is closed
- **Progress notifications** with completion alerts
- **WiFi & Mobile data** support
- **Highest quality** video selection
- Downloads saved to **Downloads folder**

### 🔗 Easy Sharing
- **Direct sharing** from X/Twitter app
- **URL auto-detection** and validation
- **Multiple URL formats** supported (twitter.com, x.com)
- **One-tap download** experience

### 🚀 Performance
- **Fast & efficient** video extraction
- **Battery optimized** background downloads
- **Minimal permissions** required
- **Lightweight** - small app size

---

## 📱 Screenshots

### Dark Mode
```
┌─────────────────────────┐
│    ☀️ (theme toggle)    │
│                         │
│      X Video            │
│    Downloader           │
│   (gradient text)       │
│                         │
│  Download videos from   │
│  X (Twitter) instantly  │
│                         │
│  ┌───────────────────┐  │
│  │ 🔗 Paste URL...   │  │
│  └───────────────────┘  │
│                         │
│  ┌───────────────────┐  │
│  │  ⬇️ Download Video│  │
│  └───────────────────┘  │
│                         │
│  Steps: 1, 2, 3...      │
└─────────────────────────┘
```

### Light Mode
Clean white background with blue accents

---

## 🛠️ Tech Stack

- **Language:** Kotlin 1.9.0
- **UI Framework:** Jetpack Compose
- **Design System:** Material Design 3
- **Architecture:** MVVM
- **Async:** Kotlin Coroutines
- **Networking:** OkHttp, Retrofit
- **Data Persistence:** DataStore Preferences
- **Download Manager:** Android DownloadManager
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)

---

## 📦 Installation

### Option 1: Android Studio

1. **Clone/Download this project**
   ```bash
   git clone https://github.com/yourusername/TwitterVideoDownloader.git
   cd TwitterVideoDownloader
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. **Build & Run**
   - Connect your Android device or start emulator
   - Click Run button (▶️)
   - App installs and launches automatically

### Option 2: GitHub Actions (No Android Studio Needed!)

1. **Fork this repository** on GitHub

2. **Enable GitHub Actions**
   - Go to Actions tab
   - Click "I understand my workflows, go ahead and enable them"

3. **Trigger Build**
   - Push any change OR
   - Go to Actions → Select workflow → Run workflow

4. **Download APK**
   - Wait for build to complete (~5-10 minutes)
   - Go to completed workflow
   - Scroll to Artifacts section
   - Download **app-debug-apk.zip**
   - Extract and install APK on your phone

### Option 3: Direct APK Installation

1. Download the latest APK from [Releases](../../releases)
2. Transfer to your Android phone
3. Enable "Install unknown apps" for your file manager
4. Tap the APK file to install

---

## 🚀 Quick Start Guide

### Using the App

1. **Open the app**
2. **Find a video on X/Twitter**
   - Open X/Twitter app
   - Find a tweet with video
   - Tap Share → Copy link
3. **Paste URL in the app**
4. **Tap "Download Video"**
5. **Close the app** - download continues!
6. **Check notification** for progress
7. **Find your video** in Downloads folder

### Changing Theme

- Tap the **☀️/🌙 icon** in top-right corner
- Theme switches instantly
- Your preference is saved automatically

---

## 📂 Project Structure

```
TwitterVideoDownloader/
├── .github/
│   └── workflows/
│       └── build.yml                 # GitHub Actions CI/CD
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/twittervideodownloader/
│   │       │   ├── MainActivity.kt           # Main UI & logic
│   │       │   └── VideoDownloadService.kt   # Video extraction
│   │       ├── res/
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts              # App dependencies
│   ├── proguard-rules.pro
│   └── .gitignore
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── build.gradle.kts                  # Project config
├── settings.gradle.kts
├── gradle.properties
├── gradlew                           # Gradle wrapper (Unix)
├── gradlew.bat                       # Gradle wrapper (Windows)
├── .gitignore
└── README.md
```

---

## 🔧 Configuration

### Minimum Requirements

- **Android Version:** 7.0 (API 24) or higher
- **Storage:** ~10 MB for app
- **Permissions:** Internet, Storage (Android 12 and below)

### Supported URL Formats

```
https://twitter.com/username/status/1234567890
https://x.com/username/status/1234567890
https://mobile.twitter.com/username/status/1234567890
Direct tweet ID: 1234567890
```

---

## 🎨 Customization

### Change App Colors

Edit `MainActivity.kt`:

```kotlin
// Dark theme colors
darkColorScheme(
    primary = Color(0xFF00D9FF),      // Change this
    secondary = Color(0xFFFF006E),    // And this
    // ...
)

// Light theme colors
lightColorScheme(
    primary = Color(0xFF0099CC),      // Change this
    secondary = Color(0xFFE91E63),    // And this
    // ...
)
```

### Change App Name

Edit `app/src/main/res/values/strings.xml`:

```xml
<string name="app_name">Your App Name</string>
```

### Modify Animations

In `MainActivity.kt`, find animation configurations:

```kotlin
animationSpec = infiniteRepeatable(
    animation = tween(8000, easing = LinearEasing), // Change duration
    repeatMode = RepeatMode.Reverse
)
```

---

## 🔐 Permissions

### Required Permissions

```xml
<!-- Always required -->
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

<!-- Only for Android 12 and below -->
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" 
                 android:maxSdkVersion="32" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"
                 android:maxSdkVersion="32" />
```

### Why These Permissions?

- **Internet:** Download videos from Twitter
- **Network State:** Check connectivity before downloads
- **Storage (old Android):** Save videos to Downloads folder

---

## 🐛 Troubleshooting

### App Won't Install
- **Solution:** Enable "Install unknown apps" in Android settings
- Go to Settings → Apps → Your file manager → Install unknown apps

### "Unable to fetch video URL"
- **Check:** Tweet actually contains a video
- **Check:** Internet connection is active
- **Try:** A different tweet

### Downloads Not Continuing in Background
- **Check:** Battery optimization is disabled for the app
- **Check:** Notifications are enabled
- **Check:** Do Not Disturb mode isn't blocking notifications

### Theme Not Saving
- **Solution:** Make sure DataStore dependency is in build.gradle.kts
- Clear app data and try again

### Build Errors in Android Studio
- **Solution:** Sync Gradle files (File → Sync Project with Gradle Files)
- Clean project (Build → Clean Project)
- Rebuild (Build → Rebuild Project)

---

## 🔄 Version History

### Version 2.0 (Current)
- ✨ Added dark/light theme toggle
- ✨ Theme persistence with DataStore
- 🔄 Enhanced background download support
- 💬 Improved success/error messages
- 🎨 Refined UI animations

### Version 1.0
- 🎉 Initial release
- 📥 Basic video download functionality
- 🎨 Dark theme only
- 🔗 Share integration

---

## 🛣️ Roadmap

Future features planned:

- [ ] Download history with search
- [ ] Multiple quality selection (HD, SD, etc.)
- [ ] Batch download support
- [ ] Built-in video player
- [ ] Download scheduler
- [ ] Custom download location
- [ ] Instagram & TikTok support
- [ ] Download speed indicator
- [ ] Pause/Resume downloads

---

## 🤝 Contributing

Contributions are welcome! Here's how:

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is for educational purposes only. 

**Disclaimer:** This app is not affiliated with, endorsed by, or connected to Twitter/X. Users must comply with Twitter's Terms of Service. Respect copyright laws and only download content you have permission to download.

---

## 🙏 Acknowledgments

- **Twitter/X** for the platform
- **Jetpack Compose** team for amazing UI toolkit
- **Material Design** for design guidelines
- **OkHttp** for networking
- **Kotlin** team for the amazing language

---

## 📞 Support

Having issues? Here's how to get help:

1. Check the [Troubleshooting](#-troubleshooting) section
2. Review [GitHub Issues](../../issues)
3. Open a new issue with:
   - Android version
   - App version
   - Steps to reproduce
   - Screenshots (if applicable)

---

## 🌟 Star This Project

If you find this app useful, please consider giving it a star ⭐ on GitHub!

---

<div align="center">

**Made with ❤️ using Jetpack Compose and Kotlin**

[Report Bug](../../issues) · [Request Feature](../../issues) · [Documentation](../../wiki)

</div>
