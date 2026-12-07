<div align="center">

<img src="./.github/assets/terehon.svg" alt="Terehon logo" width="240"/>

# Terehon

### Manga on your TV, with just the remote
A fork of [Mihon](https://github.com/mihonapp/mihon) for Android TV, made for the NVIDIA Shield.

[![Latest release](https://img.shields.io/github/v/release/WilliamWHN/terehon?label=Release&labelColor=1B1D33&color=F2C14E)](https://github.com/WilliamWHN/terehon/releases/latest)
[![License: Apache-2.0](https://img.shields.io/github/license/WilliamWHN/terehon?labelColor=1B1D33&color=F2C14E)](./LICENSE)

**[Download the APK](https://github.com/WilliamWHN/terehon/releases/latest/download/terehon.apk)** ·
[Install on a Shield](#install-on-an-nvidia-shield) ·
[Guide en français](https://utilities.thatgame.ch/terehon)

</div>

## What it adds to Mihon

Terehon does everything Mihon does, and adds:

- **Remote navigation**: lists, filters, sheets and the reader menu all work with the arrow keys, OK and Back.
- **Visible focus**: an outline shows which item is selected, even from the couch.
- **Two pages side by side** on wide screens, with the high quality renderer on by default.
- **Full resolution in the reader**: opening a chapter no longer drops some TVs to 480p.
- **Ethernet counts as Wi-Fi**, so pages load ahead on a wired TV box.
- **An entry in the Android TV launcher**, with its own banner.

Terehon installs next to Mihon and doesn't replace it.

## Install on an NVIDIA Shield

You need Android 8.0 or higher. No computer or account is needed.

1. On the Shield, install **Downloader** (by AFTVnews) from the Play Store.
2. Allow it to install apps: **Settings › Device Preferences › Security & restrictions › Unknown sources**, then turn on
   **Downloader**.
3. Open Downloader, enter this address and select **Go**:

   ```
   utilities.thatgame.ch/terehon.apk
   ```

4. When the download ends, select **Install**, then **Open**.

Menu names can differ slightly between Android versions. The same steps should work on other Android TV and Google TV
devices, but Terehon has only been tested on a Shield.

<details>
<summary>Install from a computer with adb</summary>

1. On the Shield, go to **Settings › Device Preferences › About** and select **Build** seven times to show the developer
   options.
2. In **Device Preferences › Developer options**, turn on **Network debugging**. The Shield shows its IP address.
3. On the computer, install the
   [Android platform tools](https://developer.android.com/tools/releases/platform-tools), download
   [terehon.apk](https://github.com/WilliamWHN/terehon/releases/latest/download/terehon.apk) and run:

   ```
   adb connect <Shield IP address>:5555
   adb install -r terehon.apk
   ```

4. Accept the debugging prompt on the TV, and run the command again if it failed the first time.

Turn network debugging off when you're done.

</details>

### Updates

Terehon checks this repository for new releases and offers to install them. You can also check from
**More › About › Check for updates**, or repeat the steps above: your library and settings are kept.

## Using the remote

| Where | Button | Action |
| --- | --- | --- |
| Lists | Arrows, OK | Move and open |
| Source and extension rows | Right | Reach the row's buttons, such as Latest or Pin |
| Reader | Arrows | Change page |
| Reader | OK | Show or hide the menu |
| Reader menu | Arrows | Move into the menu |
| Reader menu | Back | Close the menu |

To read from left to right, open the reader menu and change the reading mode to **Paged (left to right)**.

## Troubleshooting

- **"App not installed"**: check the free space on the device, and that Downloader is allowed to install apps.
- **Pages stay black or the reader closes**: turn off **Settings › Advanced › Use high quality renderer**. Dual pages
  need this renderer.
- **Moving from Mihon**: create a backup in Mihon (**Settings › Data and storage**), copy it to the TV and restore it
  from the same screen in Terehon.

Please report problems with Terehon [here](https://github.com/WilliamWHN/terehon/issues), not to the Mihon team.

## Building

With JDK 21 and the Android SDK:

```
./gradlew :app:assembleDebug
```

- `tv-navigation` holds the TV fixes, kept separate so they can be proposed to Mihon.
- `terehon` adds the name, icon, launcher entry, updates and defaults on top of it.

To publish a release, set `versionName` in `app/build.gradle.kts` to Mihon's version plus a fourth number, such as
`0.21.3.1`, and push the matching tag, such as `v0.21.3.1`.

## Credits

Terehon is built on the work of [Mihon](https://github.com/mihonapp/mihon) and
[its contributors](https://github.com/mihonapp/mihon/graphs/contributors). It's an independent fork, not affiliated with
or endorsed by the Mihon project.

### Disclaimer

The developers of this application have no affiliation with the content providers available, and this application hosts
zero content.

### License

<pre>
Copyright © 2015 Javier Tomás
Copyright © 2024 Mihon Open Source Project

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
</pre>
