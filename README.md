# Gepetto Utils

[![Maven Central](https://img.shields.io/maven-central/v/club.gepetto/gepetto-utils)](https://central.sonatype.com/artifact/club.gepetto/gepetto-utils)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)

Gepetto Utils is a Kotlin Multiplatform (KMP) library of Compose Multiplatform components and utility functions.
It contains the code that the Gepetto apps share: a theme, scaffolds, navigation bars, adaptive Navigation 3 layouts, images, Markdown, and platform utilities.

You write your UI one time, in `commonMain`. The same code runs on Android, iOS, Desktop and the Web.

## What Gepetto Utils does

- **Theme.** `GcTheme` applies one Material 3 theme for light and dark mode. Functions such as `sysBackgroundColor()` and `sysTextColor()` give the correct color for the current mode.
- **Adaptive navigation (Navigation 3).** `GcNavDisplay` and `GcSceneStrategy` show one, two or three panes, a bottom sheet or a dialog, from one back stack. The layout changes with the window size. You only add metadata to each destination.
- **Adaptive scaffold.** `GcAdaptiveScaffold` shows a navigation bar on narrow screens and a navigation rail on wide screens, from one list of `GcNavButton`.
- **Components.** Title bars, cards, banners, dialogs, filter buttons, dividers, a notes editor, and more.
- **Images.** `GcAsyncImage` and `GcImage` load images from URLs (Coil 3), files, bitmaps and Compose resources, with a cache and a full-screen viewer.
- **Markdown.** `GcMarkdown` shows Markdown text with the colors of the theme.
- **Platform utilities.** An HTTP client (Ktor), file access, text-to-speech, a QR code scanner, app information, and coroutine helpers.

## A pure KMP library

- The public API is in `commonMain`. You call the same functions on all platforms.
- Platform differences are hidden behind `expect`/`actual` declarations. Your common code does not need `expect`/`actual` for them.
- In `commonMain`, the library uses only multiplatform libraries: Compose Multiplatform, Material 3 Adaptive, Navigation 3, Coil 3, Ktor, Okio, kotlinx serialization, Koin, Circum and Multiplatform Markdown Renderer.
- Android uses some Android-only libraries for platform features (for example ZXing for the QR code scanner). The Android library also contains a very small native library, `gccutils`, that tells if the CPU is 64-bit or ARM.

## Targets

| Platform | KMP target |
| :--- | :--- |
| Android (minimum SDK 24) | `androidTarget` |
| Desktop JVM (tested on Windows and macOS) | `jvm("desktop")` |
| iOS device | `iosArm64` |
| iOS simulator (Apple silicon Mac) | `iosSimulatorArm64` |
| Web | `wasmJs` (browser) |

There is no `iosX64` target (iOS simulator on an Intel Mac) and no `js` target. Use `wasmJs` for the Web.

### Platform features

All the Compose components work on all targets. Some platform features are not available on all targets.
On a target without the feature, the function compiles and does nothing, or shows a placeholder. Your common code does not need a platform check.

| Feature | Android | Desktop | iOS | Web |
| :--- | :--- | :--- | :--- | :--- |
| `GcTheme`, components, scaffolds, Navigation 3 scenes | Yes | Yes | Yes | Yes |
| `GcAsyncImage`, `GcImage` from a URL or resource | Yes | Yes | Yes | Yes |
| `GcMarkdown` | Yes | Yes | Yes | Yes |
| `createPlatformHttpClient` | Yes (OkHttp) | Yes (OkHttp) | Yes (Darwin) | Yes (browser `fetch`) |
| `PlatformFile` (read and write files) | Yes | Yes | Yes | No (does nothing) |
| `gCSpeak` (text-to-speech) | Yes | Yes | Yes | No (does nothing) |
| `GcQrCodeScanner` | Yes (ZXing) | Placeholder | Placeholder | Placeholder |
| `GcHtmlView`, `GcHtmlFile` | Yes (WebView) | Message only | Raw text (`GcHtmlView`), empty (`GcHtmlFile`) | Message only |
| `BackHandler` | Yes | Does nothing | Does nothing | Does nothing |
| `GcWebPageScreen` (opens the URL in the system browser) | Yes | Yes | Yes | Yes |

## Requirements

- Kotlin 2.5.0 or later. Earlier Kotlin versions cannot read the Kotlin 2.5.0 library files.
- Compose Multiplatform 1.13.0 or later.
- Android: `compileSdk` 37.2 or later.
- Desktop: Java 21 or later. The JVM parts are compiled for Java 21.

## Installation

The library is on Maven Central. Use the latest version from the badge above.

The library declares most of its dependencies as `implementation`. If your code uses their types directly, add them to your app too.
For example, to use `GcNavDisplay` you write Navigation 3 code (`NavKey`, `entryProvider`), so you need the Navigation 3 dependencies.

```toml
# gradle/libs.versions.toml
[versions]
gepettoUtils = "<version>"
navigation3 = "1.2.2"
jetbrainsNavigation3 = "1.2.0"
lifecycleNavigation3 = "2.11.0"
kotlinxSerialization = "1.13.0"

[libraries]
gepetto-utils = { module = "club.gepetto:gepetto-utils", version.ref = "gepettoUtils" }
androidx-navigation3-runtime = { module = "androidx.navigation3:navigation3-runtime", version.ref = "navigation3" }
androidx-navigation3-ui = { module = "org.jetbrains.androidx.navigation3:navigation3-ui", version.ref = "jetbrainsNavigation3" }
androidx-lifecycle-viewmodel-navigation3 = { module = "org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-navigation3", version.ref = "lifecycleNavigation3" }
kotlinx-serialization-json = { module = "org.jetbrains.kotlinx:kotlinx-serialization-json", version.ref = "kotlinxSerialization" }
```

```kotlin
// composeApp/build.gradle.kts
plugins {
    // ... Kotlin Multiplatform, Compose, Android plugins
    kotlin("plugin.serialization")   // for @Serializable navigation keys
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.components.resources)

            implementation(libs.gepetto.utils)
            implementation(libs.androidx.navigation3.runtime)
            implementation(libs.androidx.navigation3.ui)
            implementation(libs.androidx.lifecycle.viewmodel.navigation3)
            implementation(libs.kotlinx.serialization.json)
        }
    }
}
```

The versions above are the versions that the library is built with. Newer versions usually work.
The Material 3 Adaptive libraries are `api` dependencies, so your app gets them automatically.

The library has these packages:

| Package | Contents |
| :--- | :--- |
| `club.gepetto.composeutils` | Theme, colors, components, images, platform types (`PlatformFile`, `PlatformBitmap`), HTTP client, library resources (`Res`) |
| `club.gepetto.composeutils.navigation3` | `GcNavDisplay`, `GcSceneStrategy`, back stack helpers, adaptive information |
| `club.gepetto.composeutils.scaffold` | `GcScaffold`, `GcAdaptiveScaffold`, `GcTitleWithActionIcon`, `GcTopBarTitle`, `GcDrawerItem` |
| `club.gepetto.composeutils.navbar` | `GcNavButton`, `GcNavBar`, `GcVerticalNavBar` |
| `club.gepetto.composeutils.image` | `GcImage`, `GcAsyncImage`, `GcIcon`, full-screen image views |
| `club.gepetto.composeutils.editor` | `GcNotesEditor`, `GcFileEditor` |
| `club.gepetto.composeutils.webpage` | `GcWebPageScreen`, `GcHtmlView`, `GcHtmlText`, `GcHtmlFile` |
| `club.gepetto.utils` | `GcAppInfo`, text-to-speech, `ioDispatcher`, `ioCoroutine`, `mainCoroutine` |

## Platform setup

Put the UI of your app in one common composable, for example `App()`. Then call it from each platform.

### Android

Initialize `GcAppInfo` one time. It keeps the application context, the version, and the app folder for other functions of the library.
To use `gCSpeak`, also set up text-to-speech.

```kotlin
import club.gepetto.utils.GcAppInfo
import club.gepetto.utils.gCsetupTextToSpeech

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        GcAppInfo.initialize(application)
        gCsetupTextToSpeech(applicationContext)   // only if you use gCSpeak

        setContent { App() }
    }
}
```

### iOS

```kotlin
// composeApp/src/iosMain/kotlin/MainViewController.kt
import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController { App() }
```

```swift
// iosApp/ContentView.swift
import SwiftUI
import ComposeApp   // The name of your KMP framework

struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    var body: some View {
        ComposeView().ignoresSafeArea()
    }
}
```

### Desktop (JVM)

```kotlin
fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "My Library") {
        App()
    }
}
```

### Web (Wasm)

```kotlin
@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        App()
    }
}
```

## Examples

The examples below build parts of one small app: a book library.

### 1. Theme and system colors

Wrap your app in `GcTheme`. It follows the light or dark mode of the system. You can also set the mode yourself.

```kotlin
import club.gepetto.composeutils.GcTheme
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor
import club.gepetto.composeutils.sysTextColor

@Composable
fun App() {
    var darkMode by rememberSaveable { mutableStateOf<Boolean?>(null) }   // null = follow the system

    GcTheme(darkTheme = darkMode ?: isSystemInDarkTheme()) {
        LibraryNavigation(onDarkModeChanged = { darkMode = it })
    }
}
```

Inside `GcTheme`, use the `sys...Color()` functions. They give readable colors in light mode and in dark mode:

```kotlin
@Composable
fun BookRow(book: Book, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(sysBackgroundColor())
            .clickable(onClick = onClick)
            .padding(GcSpacing.Standard),
    ) {
        Text(book.title, color = sysTextColor(), fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        Text(book.author, color = sysForegroundColor())
    }
}
```

| Function | Use it for |
| :--- | :--- |
| `sysBackgroundColor()` | Backgrounds of screens and panels |
| `sysForegroundColor()` | Icons and secondary text |
| `sysTextColor()` | Main text |
| `sysLinkColor()` | Links |
| `sysDisabledColor()` | Disabled controls |
| `sysBorderColor()` | Borders and dividers |
| `sysScrimColor()` | Scrims and action icons |
| `sysButtonBackgroundColor()` | Button backgrounds |
| `isDark()` | `true` if `GcTheme` is in dark mode |

`GcSpacing` has standard sizes: `XXSmall` (2 dp), `XSmall` (4 dp), `Small` (8 dp), `Standard` (16 dp), `Large` (32 dp), `XLarge` (64 dp) and `XXLarge` (128 dp).

To check a screen in light mode, dark mode and landscape, wrap the preview in `GcTheme`:

```kotlin
@PreviewLightDark
@Preview(name = "Landscape", widthDp = 800, heightDp = 480)
@Composable
private fun BookRowPreview() {
    GcTheme {
        BookRow(Book(id = 1, title = "Dune", author = "Frank Herbert"), onClick = {})
    }
}
```

### 2. Adaptive navigation with Navigation 3

This is the main feature of the library. You make one back stack. `GcSceneStrategy` decides how many panes to show, from the window size and from the metadata of each destination.

| Metadata | Narrow window (phone) | Medium window | Expanded window |
| :--- | :--- | :--- | :--- |
| `listPane()` then `detailPane()` | Detail only | List and detail, side by side | List and detail, side by side |
| `listPane()`, `detailPane()`, then `extraPane()` | Extra only | Detail and extra | List, detail and extra |
| `listPane(placeholder = { ... })` alone | List only | List and placeholder | List and placeholder |
| `bottomSheetPane()` | Bottom sheet over the previous screen | Bottom sheet | Bottom sheet |
| `dialogPane()` | Dialog over the previous screen | Dialog | Dialog |
| No metadata | One full screen | One full screen | One full screen |

A detail pane goes next to a list pane only if the list entry is directly before it in the back stack.

#### Destinations

```kotlin
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Destination : NavKey {
    @Serializable data object Home : Destination
    @Serializable data object Books : Destination
    @Serializable data class BookDetail(val bookId: Long) : Destination
    @Serializable data class Author(val name: String) : Destination
    @Serializable data class EditBook(val bookId: Long) : Destination
    @Serializable data class ConfirmDelete(val bookId: Long) : Destination
    @Serializable data object About : Destination
}
```

#### Navigation

```kotlin
import androidx.navigation3.runtime.entryProvider
import club.gepetto.composeutils.navigation3.GcNavDisplay
import club.gepetto.composeutils.navigation3.GcSceneStrategy
import club.gepetto.composeutils.navigation3.rememberGcSceneStrategy
import club.gepetto.composeutils.navigation3.removeUpToExclusiveAndAdd
import club.gepetto.composeutils.navigation3.removeUpToInclusive

@Composable
fun LibraryNavigation(repository: BookRepository) {
    val backStack = remember { mutableStateListOf<Destination>(Destination.Home) }
    val sceneStrategy = rememberGcSceneStrategy<Destination>()

    GcNavDisplay(
        backStack = backStack,
        sceneStrategy = sceneStrategy,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<Destination.Home> {
                HomeScreen(onOpenBooks = { backStack.add(Destination.Books) })
            }

            // The list. On a wide window, a placeholder fills the right side
            // until the user selects a book.
            entry<Destination.Books>(
                metadata = GcSceneStrategy.listPane(
                    percent = 0.35f,
                    resizeable = true,
                    placeholder = { Text("Select a book") },
                ),
            ) {
                BookListScreen(
                    books = repository.books,
                    onBookClick = { book ->
                        // Show one detail at a time: remove all entries after the list first.
                        backStack.removeUpToExclusiveAndAdd(Destination.Books, Destination.BookDetail(book.id))
                    },
                )
            }

            // The detail. It goes next to the list on medium and expanded windows.
            entry<Destination.BookDetail>(
                metadata = GcSceneStrategy.detailPane(resizeable = true),
            ) { key ->
                BookDetailScreen(
                    book = repository.book(key.bookId),
                    onAuthorClick = { backStack.add(Destination.Author(it)) },
                    onEdit = { backStack.add(Destination.EditBook(key.bookId)) },
                    onDelete = { backStack.add(Destination.ConfirmDelete(key.bookId)) },
                    onBack = { backStack.removeUpToInclusive(key) },
                )
            }

            // A third pane on expanded windows.
            entry<Destination.Author>(metadata = GcSceneStrategy.extraPane()) { key ->
                AuthorScreen(name = key.name, onBack = { backStack.removeUpToInclusive(key) })
            }

            // A bottom sheet over the current screen.
            entry<Destination.EditBook>(
                metadata = GcSceneStrategy.bottomSheetPane(closeIcon = true),
            ) { key ->
                EditBookScreen(
                    book = repository.book(key.bookId),
                    onSave = { repository.save(it); backStack.removeUpToInclusive(key) },
                )
            }

            // A dialog over the current screen.
            entry<Destination.ConfirmDelete>(metadata = GcSceneStrategy.dialogPane()) { key ->
                ConfirmDeleteDialog(
                    onConfirm = {
                        repository.delete(key.bookId)
                        backStack.removeUpToInclusive(Destination.BookDetail(key.bookId))
                    },
                    onCancel = { backStack.removeLastOrNull() },
                )
            }

            // No metadata: one full screen, with a fade transition.
            entry<Destination.About>(metadata = GcSceneStrategy.fadeTransition()) {
                AboutScreen(onBack = { backStack.removeLastOrNull() })
            }
        },
    )
}
```

#### Back stack helpers

These extension functions work on a `MutableList` of `NavKey`:

| Function | What it does |
| :--- | :--- |
| `removeUpToInclusive(key)` | Removes `key` and all entries after it. Use it to close a screen and everything it opened. |
| `removeUpToExclusive(key)` | Removes all entries after `key`. `key` stays. |
| `removeUpToExclusiveAndAdd(key, newKey)` | Removes all entries after `key`, then adds `newKey`. Use it to switch tabs below a root screen. |
| `removeUpToInclusiveAndAdd(key, newKey)` | Removes `key` and all entries after it, then adds `newKey`. |

The `key` must be in the back stack. If it is not, these functions remove all entries and then throw `NoSuchElementException`.

#### Hide the back button when the list is visible

In a two-pane layout, the list is always on screen, so a "back" button in the detail pane is not necessary.
`backButtonVisibility()` tells you if the current pane needs a back button:

```kotlin
import club.gepetto.composeutils.navigation3.backButtonVisibility
import club.gepetto.composeutils.scaffold.GcTitleWithActionIcon

@Composable
fun BookDetailScreen(book: Book, onAuthorClick: (String) -> Unit, onEdit: () -> Unit, onDelete: () -> Unit, onBack: () -> Unit) {
    Column {
        GcTitleWithActionIcon(
            title = book.title,
            title2 = book.author,
            backUsed = backButtonVisibility(),
            backClicked = onBack,
            actionIcon = Res.drawable.ic_edit,      // a drawable of your app
            actionIconClicked = onEdit,
        )
        TextButton(onClick = { onAuthorClick(book.author) }) { Text("More by ${book.author}") }
        Button(onClick = onDelete) { Text("Delete") }
    }
}
```

`LocalGcAdaptiveInfo.current` gives more information about the current pane: its type (`LIST`, `DETAIL`, `EXTRA`, `BOTTOMSHEET`, `DIALOG`, ...) and its position (`LEFT`, `RIGHT`, `CENTER`, ...).

#### Transitions

`GcNavDisplay` slides screens from the right by default. To change this:

- For all screens, give `transitionSpec` and `popTransitionSpec` to `GcNavDisplay`. For example, `{ EnterTransition.None togetherWith ExitTransition.None }` turns the animation off.
- For one screen, add `GcSceneStrategy.noTransition()`, `slideTransition()` or `fadeTransition()` to the metadata of its entry. To combine it with a pane, add the two maps: `metadata = GcSceneStrategy.detailPane() + GcSceneStrategy.fadeTransition()`.

### 3. App shell with a navigation bar or rail

`GcAdaptiveScaffold` shows the buttons as a bottom bar on a portrait phone, and as a navigation rail on a wide window.
Put `GcNavDisplay` in its content:

```kotlin
import club.gepetto.composeutils.GcE2eBox
import club.gepetto.composeutils.navbar.GcNavButton
import club.gepetto.composeutils.scaffold.GcAdaptiveScaffold

@Composable
fun LibraryApp(repository: BookRepository) {
    val backStack = remember { mutableStateListOf<Destination>(Destination.Home) }

    fun openRoot(target: Destination) {
        if (target == Destination.Home) {
            backStack.removeUpToExclusive(Destination.Home)
        } else {
            backStack.removeUpToExclusiveAndAdd(Destination.Home, target)
        }
    }

    val currentChoice = when (backStack.getOrNull(1) ?: backStack.first()) {
        Destination.Books, is Destination.BookDetail, is Destination.Author -> "books"
        Destination.About -> "about"
        else -> "home"
    }

    val buttons = listOf(
        GcNavButton(label = "Home", imageVector = Icons.Default.Home, navChoice = "home",
            onClick = { openRoot(Destination.Home) }),
        GcNavButton(label = "Books", imageVector = Icons.Default.Menu, navChoice = "books",
            onClick = { openRoot(Destination.Books) }),
        GcNavButton(label = "About", imageVector = Icons.Default.Info, navChoice = "about",
            onClick = { openRoot(Destination.About) }),
    )

    GcE2eBox(backgroundColor = sysBackgroundColor()) {
        GcAdaptiveScaffold(
            navChoice = currentChoice,          // highlights the button with this navChoice
            gcNavButtons = buttons,
            iconBackgroundColor = sysBackgroundColor(),
        ) { landscape ->
            LibraryNavDisplay(backStack, repository)   // GcNavDisplay, as in example 2
        }
    }
}
```

`GcE2eBox` applies the edge-to-edge paddings (status bar, navigation bar and display cutout). It can also show a background image, and a dark image in dark mode.
The `Icons.Default` icons need the Compose Material icons library. You can also use `resourceResIcon` with a `DrawableResource` of your app.

For a simple app without adaptive panes, use `GcScaffold`. It has slots for the top bar, the bottom bar, a navigation bar, a drawer, a bottom sheet, a snackbar and a floating action button.

### 4. Layouts that change with the screen

In a `BoxWithConstraints`, use the size helpers:

```kotlin
import club.gepetto.composeutils.isCompact
import club.gepetto.composeutils.isLandscape

@Composable
fun BookGrid(books: List<Book>, onBookClick: (Book) -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val columns = when {
            isCompact() -> 1
            isLandscape() -> 4
            else -> 2
        }
        LazyVerticalGrid(columns = GridCells.Fixed(columns)) {
            items(books, key = { it.id }) { book -> BookCard(book, onClick = { onBookClick(book) }) }
        }
    }
}
```

| Function | Returns `true` when |
| :--- | :--- |
| `isLandscape()` | The width is more than the height (and more than 400 dp) |
| `isPortrait()` | The height is more than the width |
| `isSquare()` | The width and the height are almost the same |
| `isCompact()` | The long side is less than 750 dp |
| `isLarge()` | The width or the height is more than 1000 dp |
| `isMedium()` | Not compact and not large |

Outside a `BoxWithConstraints`, use `isSystemInLandscape()`, `getScreenWidth()`, `getScreenHeight()`, `isLargeScreenDevice()` and `isExpandedScreenDevice()`.

### 5. Images

Load an image from a URL, with images for the loading time, for errors, and for an empty URL:

```kotlin
import club.gepetto.composeutils.image.GcAsyncImage

@Composable
fun BookCover(book: Book) {
    GcAsyncImage(
        url = book.coverUrl,
        contentDescription = book.title,
        contentScale = ContentScale.Crop,
        placeHolderImage = Res.drawable.cover_loading,
        errorImage = Res.drawable.cover_missing,
        fallbackImage = Res.drawable.cover_missing,
        modifier = Modifier.size(width = 120.dp, height = 180.dp).clip(RoundedCornerShape(8.dp)),
        onError = { GcLog.w("Cover failed: %s", it.throwable.message) },
    )
}
```

`GcImage` accepts many sources: a `DrawableResource`, an `ImageVector`, a `PlatformBitmap`, a file, or a URL. With `fullImageOnClick = true`, a click opens the image in a full-screen viewer:

```kotlin
GcImage(
    imageResourceRes = Res.drawable.library_map,
    size = 96.dp,
    cornerSize = 12.dp,
    fullImageOnClick = true,
    contentDescription = "Map of the library",
)
```

### 6. A help screen in Markdown

Keep the help text as a Markdown file in the Compose resources of your app (`composeResources/files/about_en.md`). Load it and show it with `GcMarkdown`:

```kotlin
import club.gepetto.composeutils.GcMarkdown
import club.gepetto.composeutils.scaffold.GcTitleWithActionIcon

@Composable
fun AboutScreen(onBack: () -> Unit) {
    val markdown by produceState("") {
        value = Res.readBytes("files/about_en.md").decodeToString()
    }

    Column(Modifier.fillMaxSize().background(sysBackgroundColor())) {
        GcTitleWithActionIcon(title = "About", backClicked = onBack)
        GcMarkdown(
            content = markdown,
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(GcSpacing.Standard),
        )
    }
}
```

`GcMarkdown` uses `sysTextColor()` and `sysLinkColor()`, so the text is readable in light and dark mode.
It does not show LaTeX math. Use plain text or Unicode symbols, such as `→` and `≤`, in your Markdown files.

### 7. Load data from the network

`createPlatformHttpClient` makes a Ktor `HttpClient` with the correct engine for each platform. Add `io.ktor:ktor-client-core` to your app to use the Ktor API.

```kotlin
import club.gepetto.composeutils.createPlatformHttpClient
import club.gepetto.utils.ioDispatcher
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json

@Serializable
data class BookDto(val id: Long, val title: String, val author: String, val coverUrl: String)

class BookApi {
    private val client = createPlatformHttpClient {
        expectSuccess = true   // throw an exception for HTTP errors
    }
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadBooks(): List<BookDto> = withContext(ioDispatcher) {
        val text = client.get("https://example.com/books.json").bodyAsText()
        json.decodeFromString(text)
    }
}
```

Load the data one time when the screen opens. `GcInitialEffect` runs its block only one time, also after a configuration change (for example, a screen rotation):

```kotlin
@Composable
fun BookListRoute(api: BookApi) {
    var books by rememberSaveable { mutableStateOf<List<BookDto>?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    GcInitialEffect {
        try {
            books = api.loadBooks()
        } catch (e: Exception) {
            error = e.message
        }
    }

    when {
        error != null -> GcGenericDialog(title = "Error", message = error!!, onClick = { error = null })
        books == null -> CircularProgressIndicator()
        else -> BookList(books!!)
    }
}
```

`ioDispatcher` is `Dispatchers.IO` on Android and Desktop, and `Dispatchers.Default` on iOS and the Web.

### 8. Files, notes and text-to-speech

`PlatformFile` works like `java.io.File` on Android, Desktop and iOS. On the Web it does nothing.

```kotlin
import club.gepetto.composeutils.PlatformFile
import club.gepetto.composeutils.editor.GcNotesEditor
import club.gepetto.utils.GcAppInfo
import club.gepetto.utils.gCSpeak

@Composable
fun BookNotes(book: Book, notesFolder: String, onClose: () -> Unit) {
    val file = remember(book.id) { PlatformFile(notesFolder, "notes_${book.id}.txt") }
    val text = remember(book.id) { if (file.exists()) file.readText() else "" }

    GcNotesEditor(
        title = "Notes: ${book.title}",
        text = text,
        onSave = { newText ->
            file.parentFile?.mkdirs()
            file.writeText(newText)
            gCSpeak("Notes saved")       // Android, Desktop and iOS
            onClose()
        },
        onCancel = onClose,
    )
}
```

On Android, use `GcAppInfo.appPackageFolder` as a folder for app files after `GcAppInfo.initialize`. On Desktop, choose a folder in the home directory of the user.

### 9. Scan a QR code (Android)

```kotlin
@Composable
fun ScanIsbnScreen(onIsbn: (String) -> Unit) {
    GcQrCodeScanner(modifier = Modifier.fillMaxSize()) { result ->
        onIsbn(result)
    }
}
```

On Desktop, iOS and the Web, `GcQrCodeScanner` shows a placeholder. To show the button only where it works, check `isAndroidPlatform`.

### 10. Library resources

The library publishes its Compose resources in the class `club.gepetto.composeutils.Res`: icons such as `gepetto_help`, `gepetto_refresh`, `gepetto_menu`, `gepetto_profile`, and backgrounds such as `gepetto_parchment`.
Your app has its own `Res` class, so import the library class with another name:

```kotlin
import club.gepetto.composeutils.Res as GcRes
import club.gepetto.composeutils.gepetto_help

GcIcon(imageResourceRes = GcRes.drawable.gepetto_help, size = 32.dp, contentDescription = "Help")
```

## Component list

| Component | What it is |
| :--- | :--- |
| `GcTheme` | Material 3 theme for light and dark mode |
| `GcE2eBox` | Box with edge-to-edge paddings, an optional background image, a shade and a progress indicator |
| `GcScaffold` | Scaffold with top bar, bottom bar, navigation bar, drawer, bottom sheet, snackbar and button slots |
| `GcAdaptiveScaffold` | Scaffold that shows a navigation bar or a navigation rail, from a list of `GcNavButton` |
| `GcNavBar`, `GcVerticalNavBar` | A row or a column of `GcNavButton` |
| `GcTitleWithActionIcon` | Title bar with back, close, menu, power-off and action icons |
| `GcTopBarTitle` | Title with a rounded or flat style |
| `GcDrawerItem` | Item for a navigation drawer |
| `GcNavDisplay` | Navigation 3 display with default transitions and decorators |
| `GcSceneStrategy` | List, detail, extra, bottom sheet, dialog and flip panes |
| `GcCard` | Card that gives a modifier to its content |
| `GcBanner` | Text or content on a parchment image |
| `GcBubbleComment` | Speech bubble |
| `GcGenericDialog` | Dialog with a title, a message and one button |
| `GcFilterButton` | Button that shows a label and the current selection |
| `GcSwitchButton`, `GcSlider` | Custom switch and slider drawings |
| `GcDottedLineDivider` | Horizontal or vertical dotted line |
| `GcPortraitInLandscape` | Shows portrait content in the center of a landscape screen |
| `GcMarkdown` | Markdown text with theme colors |
| `GcImage`, `GcAsyncImage`, `GcIcon` | Images from resources, files, bitmaps and URLs |
| `GcFullImagePopup`, `GcFullImageCarousel` | Full-screen image viewer and carousel |
| `GcNotesEditor`, `GcFileEditor` | Text editors with save and cancel |
| `GcWebPageScreen` | Opens a URL in the browser of the system |
| `GcHtmlView`, `GcHtmlText`, `GcHtmlFile` | HTML content (full support on Android only) |
| `GcQrCodeScanner`, `QrCodeView` | QR code scanner and QR code image (Android only) |
| `GcInitialEffect` | Runs a block one time, also after a configuration change |
| `BackHandler` | System back button (Android only) |
| `textWithLinks`, `getLinkFromText` | Find links in text |

## Build from source

You need JDK 21. To build the iOS targets, you need a Mac with Xcode. To build the Android native library, you need the Android NDK and CMake.

```bash
./gradlew :gepetto-utils:desktopTest :gepetto-utils:testDebugUnitTest
./gradlew publishToMavenLocal
```

`publishToMavenLocal` puts the library in `~/.m2/repository`. To use it, add `mavenLocal()` to the repositories of your app.

## Related libraries

- [Circum](https://github.com/lcvaldetaro/circum): MVI intent processors for Compose Multiplatform. Gepetto Utils uses it.
- [gclog](https://github.com/lcvaldetaro/gclog): a multiplatform logger. The examples above use `GcLog`.

## Issues

Report problems and requests on [GitHub Issues](https://github.com/lcvaldetaro/gepetto-utils/issues).

## License

Copyright 2024-2026 Luiz Claudio Valdetaro.

This library is licensed under the [Apache License, Version 2.0](LICENSE).
