# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

Testomania is a single-module Android quiz app (`:testomania`) covering many kinds of tests (tech topics such as Linux/Docker/SQL, plus general-knowledge categories). It is open source and meant to showcase clean architecture: Kotlin, MVVM, single Activity, Jetpack Compose, Hilt, Retrofit + Moshi, Coroutines/Flow. UI philosophy from the README: controls sit low on the screen (thumb reach) and information sits high.

## Commands

```bash
./gradlew :testomania:assembleDebug        # build debug APK
./gradlew :testomania:installDebug         # install on running device/emulator
./gradlew testDebugUnitTest                # unit tests (CI runs `testDebug`)
./gradlew lintDebug                        # lint; CI fails the build on lint errors
./gradlew :testomania:testDebugUnitTest --tests "com.earth.testomania.skills.data.GeneralSkillsMathematicalRepoTest"   # single test class
```

- CI (`.github/workflows/gradle-testDebug.yml`) runs `testDebug` and `lintDebug`. Run both before pushing.
- `assembleRelease` / `bundleRelease` need `keystore.jks` and the `KEYSTORE_*` env vars; they fail locally without them. Debug builds don't need them. R8 can be checked with `:testomania:minifyReleaseWithR8`.
- Toolchain: AGP 9 (Kotlin is built into AGP, so there is no `kotlin-android` plugin), KSP only (no kapt), Java 17. Versions live in `gradle/libs.versions.toml`; Compose and Firebase versions come from their BOMs, so don't pin them individually.
- `compileSdk` is 37.1 (set through the AGP 9 `compileSdk { version = release(..) { minorApiLevel = 1 } }` DSL). Gradle auto-downloads the platform if it's missing.

## Architecture

Package-by-feature under `testomania/src/main/kotlin/com/earth/testomania/`: `home_screen`, `quiz_screen`, `result_screen`, `skills`, `quiz_categories`, `apis`, `common`, `di`, `ui`.

**Navigation (Compose Destinations 2.x, KSP-generated).** `MainActivity` hosts a single `DestinationsNavHost(navGraph = NavGraphs.root)`. Screens are `@Destination<RootGraph>(route = ...)` composables. Generated classes live in `com.ramcosta.composedestinations.generated` and are not checked in. Their names derive from the **route string**, not the function name: route `"home/linux"` gives `HomeLinuxDestination`, and `"home/about"` gives `HomeAboutDestination`. `HomeScreenViewModel` lists the home tiles using these generated destinations. Adding or renaming a route changes the generated name.

**Quiz categories follow one repeated pattern.** Each file in `quiz_categories/` (e.g. `LinuxDestination.kt`) contains, in one file:
1. a `ROUTE_*` constant,
2. a `@Destination` composable that calls the shared `MainQuizScreen(navigator, viewModel)`,
3. a `Get*UseCase` extending `QuizApiBaseUrlUseCase` (or `OpenTDBApiBaseUrlUseCase`), which picks the category,
4. a `@HiltViewModel` extending `DestinationViewModel`.

To add a category, copy an existing file, register it as a tile in `HomeScreenViewModel`, and add the string and drawable resources. Several file names are misspelled (`GeneralKnowelage.kt`, `CelebritiesDestina.kt`) and two contain spaces (`DockerDestination .kt`). Mind that when scripting edits.

**Data flow.** `DestinationViewModel` collects `GetQuizUseCase()`, which wraps a repository `Flow<DataState<...>>` (Loading/Success/Error) and maps `Quiz` to `QuizUIState`. The ViewModel exposes `data` (a Compose `mutableStateListOf`) and `error` (a `SharedFlow` of string resource ids). Two quiz backends sit behind repositories, each with its own Hilt module that supplies its own Retrofit instance: `apis/quiz/quizapi` (tech categories) and `apis/quiz/opentdb` (opentdb.com, general knowledge). `skills/` is a separate feature (math skills tests, `SkillzTestScreen`) and has the only unit test.

**Quiz screen.** `MainQuizScreen` is a `HorizontalPager` (foundation pager) of questions with a `BottomBar` and a feedback `ModalBottomSheetLayout`. UI is Orbit (`kiwi.orbit.compose`) for controls, theming, text fields and toasts, plus Material 3 for `BottomAppBar`, `ModalBottomSheet` and ripple. Material 2 is gone. Bottom sheets go through `SheetController` / `AppModalSheet` (`common/custom_ui_components`). Toasts use Orbit's `ToastHostState` via `showToast`.

## Gotchas

- **Library resources need their own `R`.** Non-transitive R classes are on, so Orbit drawables are referenced as `kiwi.orbit.compose.icons.R.drawable.ic_orbit_*` and `kiwi.orbit.compose.illustrations.R.drawable.il_orbit_*`, not `com.earth.testomania.R`.
- **Orbit lint rule** `MaterialDesignInsteadOrbitDesign` is an error in `lintDebug` (and CI). Use the Orbit equivalent of any Material control (`Button`, `TextField`, `ToastHost`, ...) instead of suppressing it.
- **Edge-to-edge** is enabled via `enableEdgeToEdge()` in `MainActivity`; screens apply their own `statusBarsPadding()` / `navigationBarsPadding()`. Don't put a `ConstraintLayout` around content that references an unconstrained `createRefs()` item. The newer ConstraintLayout then wraps the content's height instead of filling the screen (this broke the home grid once).
- **Firebase:** `google-services.json` is committed under `testomania/`, but CI overwrites it from a secret for release builds. Crashlytics is disabled for debug builds; the `log()` helper in `common/Util.kt` routes to Logcat in debug and Crashlytics in release.
- **QuizAPI key** (tech categories) is not in the repo. Put `QUIZ_API_KEY=...` in `local.properties`, or set the `QUIZ_API_KEY` env var (CI uses a repository secret). It is exposed as `BuildConfig.QUIZ_API_KEY` and sent as `Authorization: Bearer`. Without it the app builds but those categories return 401.
- Renovate (`renovate.json`) opens dependency PRs, so version bumps may already be in flight.
