<p align="center">
  <a href="https://github.com/jeremykenedy/glass-cadence#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.17fb6bb7902c.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.519eeb015a91.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.7446c86d7821.svg"><img src="art/banner-light.79d4f2aa0777.svg#gh-light-mode-only" alt="Glass Cadence" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/glass-cadence#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.ccdeaeb4199c.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.dc8395eb37c0.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.e99437ca7a65.svg"><img src="art/banner-dark.7e2f14e2dffe.svg#gh-dark-mode-only" alt="Glass Cadence" width="800"></picture></a>
</p>

<p align="center">Waves of polished glass.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
  <a href="https://github.com/jeremykenedy/glass-cadence/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/glass-cadence/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/glass-cadence/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/glass-cadence?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-pink.svg" alt="Sponsor on GitHub"></a>
</p>

[Download Glass Cadence 1.0.0](https://github.com/jeremykenedy/glass-cadence/releases/tag/v1.0.0) and choose **Preview animation** to try it on your TV. If you enjoy it, please star this repository on GitHub.

[![Waves of polished glass on Fire TV](art/screenshots/preview-firetv.png)](docs/CONFIGURATION.md)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you can do | Guide |
| --- | --- | --- |
| Columns | Choose broad, regular or fine. | [Scene controls](docs/CONFIGURATION.md) |
| Palette | Switch between azure, opal and sunset. | [Colors](docs/CONFIGURATION.md) |
| Reflections and rhythm | Use Columns to set the width of the glass. Enable Reflections to add a mirrored image below the columns. | [Controls](docs/CONFIGURATION.md) |
| Motion and lighting | Change the pace and brightness or randomize the next session. | [Settings](docs/CONFIGURATION.md) |

## Requirements

Android 6.0 (API 23) or newer with OpenGL ES 2.0. The installer needs Python 3 and ADB with an authorized TV connection. See the [device checks](docs/VERIFICATION.md) for measured results.

## Installation

Download [the APK and checksum](https://github.com/jeremykenedy/glass-cadence/releases/tag/v1.0.0). From a checkout of this repository, the guided installer can also download and check the latest release.

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Open **Glass Cadence** and choose **Preview animation**. Press Back to return. Use your TV's screensaver picker to make Glass Cadence active. Installing it leaves the current screensaver and sleep timer in place.

Repeat the installer command to update without deleting preferences. Select another screensaver before uninstalling with `python3 install.py --serial YOUR_TV_IP:5555 --uninstall`. The installer does not change screensaver selection or TV timers. Uninstalling removes this app's preferences.

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, screensaver installation, launcher choices, TV timers and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Use a Toolkit version that lists `glass-cadence`. The install command also updates an existing copy. Select a different screensaver before removal.

```sh
firetv-screensavers --install=glass-cadence --yes
firetv-set-screensaver --set=glass-cadence --yes
firetv-screensavers --uninstall=glass-cadence --yes --force
```

Fire TV UI discovers an installed protected DreamService and opens its app-owned settings. If your download catalog omits Glass Cadence, use the standalone installer above.

## Documentation

- [Controls and screenshots](docs/CONFIGURATION.md)
- [Device checks](docs/VERIFICATION.md)
- [Build and tests](docs/BUILDING.md)
- [Integration guide](docs/INTEGRATION.md)
- [Release notes](docs/v1.0.0.md)

## License

Glass Cadence is licensed under the [Apache License 2.0](LICENSE). See [NOTICE](NOTICE).
