# La Meva Primera APP

"Hello World" en **Kotlin Multiplatform** amb **Compose Multiplatform** per a tres plataformes:

- 📱 **Android**
- 🖥️ **Escriptori** (JVM: Windows, macOS, Linux)
- 🌐 **Web** (Kotlin/Wasm)

La pantalla té tres composables senzills, definits un sol cop a `shared` i compartits per les tres plataformes:

1. `Salutacio()`: un `Text` amb "Hello World!"
2. `Estrella()`: una `Image` carregada des de `composeResources/drawable`
3. `CaixaBlava()`: una `Box` de 120 dp de color blau

## Estructura

```
LaMevaPrimeraAPP/
├── shared/       ← codi comú: App.kt + recursos (composeResources)
├── androidApp/   ← MainActivity (punt d'entrada Android)
├── desktopApp/   ← main() amb Window (punt d'entrada escriptori)
└── webApp/       ← main() amb ComposeViewport + index.html (punt d'entrada web)
```

Des de l'AGP 9, el plugin de Kotlin Multiplatform no es pot combinar amb `com.android.application` dins del mateix mòdul. Per això el codi comú és en un mòdul `shared` (amb `com.android.kotlin.multiplatform.library`) i cada plataforma té el seu mòdul d'entrada.

## Com executar-la

Obre el projecte amb **Android Studio** (o IntelliJ IDEA amb el plugin de Kotlin Multiplatform).

| Plataforma | Des de l'IDE | Des del terminal |
|---|---|---|
| Android | Configuració `androidApp` ▶ | `./gradlew :androidApp:installDebug` |
| Escriptori | Funció `main` de `desktopApp` ▶ | `./gradlew :desktopApp:run` |
| Web | — | `./gradlew :webApp:wasmJsBrowserDevelopmentRun` |

## Versions

Kotlin 2.4.20 · Compose Multiplatform 1.12.2 · AGP 9.2.1 · Gradle 9.5.0 · JDK 17 o superior
