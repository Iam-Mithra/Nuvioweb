<div align="center">

  <img src="https://nuvio.tv/assets/nuvio-app-logo-wordmark.webp" alt="Nuvio" width="320" />

  <h1>Nuvio Web</h1>

  <p>
    A free, open-source media Web & Progressive Web App (PWA) built with Compose Multiplatform (Wasm / JS).
    <br />
    Bring your own sources. Nuvio Web turns them into a library with artwork, ratings, subtitles, and your place saved directly in your browser.
  </p>

  [Website](https://nuvio.tv) · [GitHub Repository](https://github.com/NuvioMedia/NuvioMobile) · [Support Nuvio](https://nuvio.tv/support)

</div>

## Overview

**Nuvio Web** is the Progressive Web App (PWA) port and web edition of Nuvio, powered by **Compose Multiplatform** targeting WebAssembly / Kotlin/JS (`wasmJs`).

## Attribution & Acknowledgments

This project is directly based on the original work of the **[Nuvio / Nuvio Mobile](https://github.com/NuvioMedia/NuvioMobile)** project by the Nuvio Media team and contributors. All core application design, architectural foundations, and features originate from the Nuvio Mobile project. We gratefully acknowledge and credit the original Nuvio Mobile authors and open-source contributors.

## Setup & Build Instructions

### Prerequisites

- Java Development Kit (JDK 17 or higher recommended)
- Node.js (managed automatically via Gradle / Kotlin Wasm plugin during build)

### Development Server (PWA Live Launch)

To run the local development server with hot-reloading for WebAssembly/JS:

```bash
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

Once started, navigate to `http://localhost:8080` (or the port specified in terminal output) to view and test the application in your browser.

### Production Build (PWA Distribution)

To build the static Progressive Web App distribution bundle for deployment:

```bash
./gradlew :composeApp:wasmJsBrowserDistribution
```

The compiled web assets and PWA files will be generated in `composeApp/build/dist/wasmJs/productionExecutable/`.

## License

[GNU General Public License v3.0](./LICENSE)
