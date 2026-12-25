# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `glass-cadence` |
| Repository | `jeremykenedy/glass-cadence` |
| Package | `com.jeremykenedy.glasscadence` |
| Dream | `com.jeremykenedy.glasscadence/.CadenceDreamService` |
| Settings | `com.jeremykenedy.glasscadence/.SettingsActivity` |
| APK | `glass-cadence.apk` |
| Checksum | `glass-cadence.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.glasscadence.settings/schema` |
| Values | `content://com.jeremykenedy.glasscadence.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/glass-cadence/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `50364b636f9e0600ed21559858654749e03356461cb944f17bc9ec7ae951afc5`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.glasscadence.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.glasscadence.settings/settings --bind key:s:palette --bind value:s:opal
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.glasscadence/.PreviewActivity`. API 23 is the minimum. The Apache-2.0 release APK has 74661 bytes. Its SHA-256 digest is `06d8e28226052def844103ae71564d126bc6c29925d3c0436283502b2ac032a0`.
