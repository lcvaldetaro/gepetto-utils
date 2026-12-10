@file:kotlin.jvm.JvmName("GcThemeKt")
@file:kotlin.jvm.JvmMultifileClass
package club.gepetto.composeutils

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val Purple200 = Color(0xFFBB86FC)
val Purple500 = Color(0xFF6200EE)
val Purple700 = Color(0xFF3700B3)
val Teal200 = Color(0xFF03DAC5)
val graySurface = Color(0xFF202124)
val grayBackground = Color(0xFF444444)
val lightGrayBackground = Color(0xFFCCCCCC)
val Blue100 = Color(0xff4792c7)
val Blue200 = Color(0xff1f84e6)
val blackBackground = Color(0xff000000)

val light_primary = Color(0xFF825500)
val light_onPrimary = Color(0xFFFFFFFF)
val light_primaryContainer = Color(0xFFFFDDB3)
val light_onPrimaryContainer = Color(0xFF291800)
val light_secondary = Color(0xFF6F5B40)
val light_onSecondary = Color(0xFFFFFFFF)
val light_secondaryContainer = Color(0xFFFBDEBC)
val light_onSecondaryContainer = Color(0xFF271904)
val light_tertiary = Color(0xFF51643F)
val light_onTertiary = Color(0xFFFFFFFF)
val light_tertiaryContainer = Color(0xFFD4EABB)
val light_onTertiaryContainer = Color(0xFF102004)
val light_error = Color(0xFFBA1A1A)
val light_errorContainer = Color(0xFFFFDAD6)
val light_onError = Color(0xFFFFFFFF)
val light_onErrorContainer = Color(0xFF410002)
val light_background = Color(0xFFFFFBFF)
val light_onBackground = Color(0xFF1F1B16)
val light_surface = Color(0xFFFFFBFF)
val light_onSurface = Color(0xFF1F1B16)
val light_surfaceVariant = Color(0xFFF0E0CF)
val light_onSurfaceVariant = Color(0xFF4F4539)
val light_outline = Color(0xFF817567)
val light_inverseOnSurface = Color(0xFFF9EFE7)
val light_inverseSurface = Color(0xFF34302A)
val light_inversePrimary = Color(0xFFFFB951)
val light_shadow = Color(0xFF000000)
val light_surfaceTint = Color(0xFF825500)
val light_outlineVariant = Color(0xFFD3C4B4)
val light_scrim = Color(0xFF000000)

val dark_primary = Color(0xFFFFB951)
val dark_onPrimary = Color(0xFF452B00)
val dark_primaryContainer = Color(0xFF633F00)
val dark_onPrimaryContainer = Color(0xFFFFDDB3)
val dark_secondary = Color(0xFFDDC2A1)
val dark_onSecondary = Color(0xFF3E2D16)
val dark_secondaryContainer = Color(0xFF56442A)
val dark_onSecondaryContainer = Color(0xFFFBDEBC)
val dark_tertiary = Color(0xFFB8CEA1)
val dark_onTertiary = Color(0xFF243515)
val dark_tertiaryContainer = Color(0xFF3A4C2A)
val dark_onTertiaryContainer = Color(0xFFD4EABB)
val dark_error = Color(0xFFFFB4AB)
val dark_errorContainer = Color(0xFF93000A)
val dark_onError = Color(0xFF690005)
val dark_onErrorContainer = Color(0xFFFFDAD6)
val dark_background = Color(0xFF1F1B16)
val dark_onBackground = Color(0xFFEAE1D9)
val dark_surface = Color(0xFF1F1B16)
val dark_onSurface = Color(0xFFEAE1D9)
val dark_surfaceVariant = Color(0xFF4F4539)
val dark_onSurfaceVariant = Color(0xFFD3C4B4)
val dark_outline = Color(0xFF9C8F80)
val dark_inverseOnSurface = Color(0xFF1F1B16)
val dark_inverseSurface = Color(0xFFEAE1D9)
val dark_inversePrimary = Color(0xFF825500)
val dark_shadow = Color(0xFF000000)
val dark_surfaceTint = Color(0xFFFFB951)
val dark_outlineVariant = Color(0xFF4F4539)
val dark_scrim = Color(0xFF000000)


val seed = Color(0xFF825500)

private var darkThemeStatic = false

// No gCresetDarkMode needed for desktop


/**
 * A MaterialTheme wrapper for Gepetto applications that applies custom typography, shapes, and color schemes based on dark theme configuration.
 *
 * @param darkTheme Whether to render components in dark mode style.
 * @param content The composable content inside the theme container.
 */
@Composable
fun GcTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    darkThemeStatic = darkTheme

    val colorScheme =
        if (darkTheme) MaterialTheme.colorScheme.copy(
            /*primary = Color(0xFFFFB951),
            onPrimary = Color(0xFF452B00),
            primaryContainer = Color(0xFF633F00),
            onPrimaryContainer = Color(0xFFFFDDB3),
            secondary = Color(0xFFDDC2A1),
            onSecondary = Color(0xFF3E2D16),
            secondaryContainer = Color(0xFF56442A),
            onSecondaryContainer = Color(0xFFFBDEBC),
            tertiary = Color(0xFFB8CEA1),
            onTertiary = Color(0xFF243515),
            tertiaryContainer = Color(0xFF3A4C2A),
            onTertiaryContainer = Color(0xFFD4EABB),
            error = Color(0xFFFFB4AB),
            errorContainer = Color(0xFF93000A),
            onError = Color(0xFF690005),
            onErrorContainer = Color(0xFFFFDAD6),
            surfaceVariant = Color(0xFF4F4539),
            onSurfaceVariant = Color(0xFFD3C4B4),
            outline = Color(0xFF9C8F80),
            inverseOnSurface = Color(0xFF1F1B16),
            inverseSurface = Color(0xFFEAE1D9),
            inversePrimary = Color(0xFF825500),
            surfaceTint = Color(0xFFFFB951),
            outlineVariant = Color(0xFF4F4539),
            scrim = Color(0xFF000000),*/
            background = darkbackgroundColor,
            surface = darkbackgroundColor,
            surfaceContainer = darkbackgroundColor,
            onSurface = darktextColor,
            onBackground = darktextColor,
            primary = darktextColor,
            onPrimary = darkbackgroundColor
        )
        else
            MaterialTheme.colorScheme.copy(
                background = lightbackgroundColor,
                surface = lightbackgroundColor,
                onSurface = lighttextColor,
                onBackground = lighttextColor,
                primary = lighttextColor,
                onPrimary = lightbackgroundColor
            )

    MaterialTheme(
        typography = Typography,
        shapes = shapes,
        colorScheme = colorScheme
    ) {
        Surface {
            CompositionLocalProvider(LocalContentColor provides colorScheme.onBackground) {
                content()
            }
        }
    }
}

// Set of Material typography styles to start with
val Typography = Typography()

val shapes = Shapes(
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(16.dp)
)

private var lightforegroundColor = Color.Black
internal var lightbackgroundColor = Color.White
private var lightdisabledColor = Color(red=0, green = 0, blue = 0, alpha = 90)
private var lightlinkColor = Color.Blue
private var lightscrimColor = Color(0x73000000)
private var lighttextColor = Color.Black
private var lightbuttonBackgroundColor = lightGrayBackground

/**
 * Configures the light mode theme color definitions.
 *
 * @param foregroundColor The foreground tint color.
 * @param backgroundColor The primary background color.
 * @param disabledColor The color used for disabled states.
 * @param linkColor The color used for hyperlinks.
 * @param scrimColor The color of background overlay scrims.
 * @param textColor The default text content color.
 * @param buttonBackgroundColor The background color of action buttons.
 */
@Composable
fun setLightThemeColors(
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = sysBackgroundColor(),
    disabledColor: Color = sysDisabledColor(),
    linkColor: Color = sysLinkColor(),
    scrimColor: Color = sysScrimColor(),
    textColor: Color = sysTextColor(),
    buttonBackgroundColor: Color = sysButtonBackgroundColor(),
) {
    lightforegroundColor = foregroundColor
    lightbackgroundColor = backgroundColor
    lightdisabledColor = disabledColor
    lightlinkColor = linkColor
    lightscrimColor = scrimColor
    lighttextColor = textColor
    lightbuttonBackgroundColor = buttonBackgroundColor
}

private var darkforegroundColor = Color.White
internal var darkbackgroundColor = Color.Black
private var darkdisabledColor = Color(red=255, green =255, blue =255, alpha = 10)
private var darklinkColor = Blue100
private var darkscrimColor = Color(0xA6000000)
private var darktextColor = Color.White
private var darkbuttonBackgroundColor = grayBackground

/**
 * Configures the dark mode theme color definitions.
 *
 * @param foregroundColor The foreground tint color in dark mode.
 * @param backgroundColor The primary background color in dark mode.
 * @param disabledColor The color used for disabled states in dark mode.
 * @param linkColor The color used for hyperlinks in dark mode.
 * @param scrimColor The color of background overlay scrims in dark mode.
 * @param textColor The default text content color in dark mode.
 * @param buttonBackgroundColor The background color of action buttons in dark mode.
 */
@Composable
fun setDarkThemeColors(
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = sysBackgroundColor(),
    disabledColor: Color = sysDisabledColor(),
    linkColor: Color = sysLinkColor(),
    scrimColor: Color = sysScrimColor(),
    textColor: Color = sysTextColor(),
    buttonBackgroundColor: Color = sysButtonBackgroundColor(),
) {
    darkforegroundColor = foregroundColor
    darkbackgroundColor = backgroundColor
    darkdisabledColor = disabledColor
    darklinkColor = linkColor
    darkscrimColor = scrimColor
    darktextColor = textColor
    darkbuttonBackgroundColor = buttonBackgroundColor
}

/**
 * Checks whether the current active theme is set to dark mode.
 *
 * @return True if dark mode is active, false otherwise.
 */
@Composable
fun isDark () : Boolean {
    return darkThemeStatic
}

/**
 * Explicitly overwrites the theme dark mode configuration state.
 *
 * @param mode True to force dark mode, false to force light mode.
 */
fun resetDarkMode (mode: Boolean) {
    darkThemeStatic = mode
}


/**
 * Retrieves the disabled state color corresponding to the active theme.
 *
 * @return The disabled color.
 */
@Composable
fun sysDisabledColor () : Color {
    return if (isDark())
        darkdisabledColor
    else
        lightdisabledColor
}

/**
 * Retrieves the border color corresponding to the active theme.
 *
 * @return The border color.
 */
@Composable
fun sysBorderColor () : Color {
    return if (isDark())
        Color.DarkGray
    else
        lightdisabledColor
}

/**
 * Retrieves the primary background color corresponding to the active theme.
 *
 * @return The background color.
 */
@Composable
fun sysBackgroundColor () : Color {
    return if (isDark())
        darkbackgroundColor
    else
        lightbackgroundColor
}

/**
 * Retrieves the hyperlink color corresponding to the active theme.
 *
 * @return The hyperlink color.
 */
@Composable
fun sysLinkColor () : Color {
    return if (isDark())
        darklinkColor
    else
        lightlinkColor
}


/**
 * Retrieves the foreground color corresponding to the active theme.
 *
 * @return The foreground color.
 */
@Composable
fun sysForegroundColor () : Color {
    return if (isDark())
        darkforegroundColor
    else
        lightforegroundColor
}

/**
 * Retrieves the background scrim overlay color corresponding to the active theme.
 *
 * @return The scrim color.
 */
@Composable
fun sysScrimColor () : Color {
    return if (isDark())
        darkscrimColor
    else
        lightscrimColor
}

/**
 * Retrieves the standard text content color corresponding to the active theme.
 *
 * @return The text color.
 */
@Composable
fun sysTextColor () : Color {
    return if (isDark())
        darktextColor
    else
        lighttextColor
}

/**
 * Retrieves the default button background color corresponding to the active theme.
 *
 * @return The button background color.
 */
@Composable
fun sysButtonBackgroundColor () : Color {
    return if (isDark())
        darkbuttonBackgroundColor
    else
        lightbuttonBackgroundColor
}

/*
val darkcolors  = ColorScheme(primary=Color(0.40392157, 0.3137255, 0.6431373, 1.0, sRGB IEC61966-2.1)onPrimary=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)primaryContainer=Color(0.91764706, 0.8666667, 1.0, 1.0, sRGB IEC61966-2.1)onPrimaryContainer=Color(0.12941177, 0.0, 0.3647059, 1.0, sRGB IEC61966-2.1)inversePrimary=Color(0.8156863, 0.7372549, 1.0, 1.0, sRGB IEC61966-2.1)secondary=Color(0.38431373, 0.35686275, 0.44313726, 1.0, sRGB IEC61966-2.1)onSecondary=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)secondaryContainer=Color(0.9098039, 0.87058824, 0.972549, 1.0, sRGB IEC61966-2.1)onSecondaryContainer=Color(0.11372549, 0.09803922, 0.16862746, 1.0, sRGB IEC61966-2.1)tertiary=Color(0.49019608, 0.32156864, 0.3764706, 1.0, sRGB IEC61966-2.1)onTertiary=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)tertiaryContainer=Color(1.0, 0.84705883, 0.89411765, 1.0, sRGB IEC61966-2.1)onTertiaryContainer=Color(0.19215687, 0.06666667, 0.11372549, 1.0, sRGB IEC61966-2.1)background=Color(0.0, 0.0, 0.0, 1.0, sRGB IEC61966-2.1)              onBackground=Color(0.11372549, 0.105882354, 0.1254902, 1.0, sRGB IEC61966-2.1)surface=Color(0.99607843, 0.96862745, 1.0, 1.0, sRGB IEC61966-2.1)onSurface=Color(0.11372549, 0.105882354, 0.1254902, 1.0, sRGB IEC61966-2.1)surfaceVariant=Color(0.90588236, 0.8784314, 0.9254902, 1.0, sRGB IEC61966-2.1)onSurfaceVariant=Color(0.28627452, 0.27058825, 0.30980393, 1.0, sRGB IEC61966-2.1)surfaceTint=Color(0.40392157, 0.3137255, 0.6431373, 1.0, sRGB IEC61966-2.1)inverseSurface=Color(0.19607843, 0.18431373, 0.20784314, 1.0, sRGB IEC61966-2.1)inverseOnSurface=Color(0.9607843, 0.9372549, 0.96862745, 1.0, sRGB IEC61966-2.1)error=Color(0.7019608, 0.14901961, 0.11764706, 1.0, sRGB IEC61966-2.1)onError=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)errorContainer=Color(0.9764706, 0.87058824, 0.8627451, 1.0, sRGB IEC61966-2.1)onErrorContainer=Color(0.25490198, 0.05490196, 0.043137256, 1.0, sRGB IEC61966-2.1)outline=Color(0.4745098, 0.45490196, 0.49411765, 1.0, sRGB IEC61966-2.1)outlineVariant=Color(0.7921569, 0.76862746, 0.8156863, 1.0, sRGB IEC61966-2.1)scrim=Color(0.0, 0.0, 0.0, 1.0, sRGB IEC61966-2.1)surfaceBright=Color(0.99607843, 0.96862745, 1.0, 1.0, sRGB IEC61966-2.1)surfaceDim=Color(0.87058824, 0.84705883, 0.88235295, 1.0, sRGB IEC61966-2.1)surfaceContainer=Color(0.9529412, 0.92941177, 0.96862745, 1.0, sRGB IEC61966-2.1)surfaceContainerHigh=Color(0.9254902, 0.9019608, 0.9411765, 1.0, sRGB IEC61966-2.1)surfaceContainerHighest=Color(0.9019608, 0.8784314, 0.9137255, 1.0, sRGB IEC61966-2.1)surfaceContainerLow=Color(0.96862745, 0.9490196, 0.98039216, 1.0, sRGB IEC61966-2.1)surfaceContainerLowest=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1))
val lightcolors = ColorScheme(primary=Color(0.40392157, 0.3137255, 0.6431373, 1.0, sRGB IEC61966-2.1)onPrimary=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)primaryContainer=Color(0.91764706, 0.8666667, 1.0, 1.0, sRGB IEC61966-2.1)onPrimaryContainer=Color(0.12941177, 0.0, 0.3647059, 1.0, sRGB IEC61966-2.1)inversePrimary=Color(0.8156863, 0.7372549, 1.0, 1.0, sRGB IEC61966-2.1)secondary=Color(0.38431373, 0.35686275, 0.44313726, 1.0, sRGB IEC61966-2.1)onSecondary=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)secondaryContainer=Color(0.9098039, 0.87058824, 0.972549, 1.0, sRGB IEC61966-2.1)onSecondaryContainer=Color(0.11372549, 0.09803922, 0.16862746, 1.0, sRGB IEC61966-2.1)tertiary=Color(0.49019608, 0.32156864, 0.3764706, 1.0, sRGB IEC61966-2.1)onTertiary=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)tertiaryContainer=Color(1.0, 0.84705883, 0.89411765, 1.0, sRGB IEC61966-2.1)onTertiaryContainer=Color(0.19215687, 0.06666667, 0.11372549, 1.0, sRGB IEC61966-2.1)background=Color(0.99607843, 0.96862745, 1.0, 1.0, sRGB IEC61966-2.1)onBackground=Color(0.11372549, 0.105882354, 0.1254902, 1.0, sRGB IEC61966-2.1)surface=Color(0.99607843, 0.96862745, 1.0, 1.0, sRGB IEC61966-2.1)onSurface=Color(0.11372549, 0.105882354, 0.1254902, 1.0, sRGB IEC61966-2.1)surfaceVariant=Color(0.90588236, 0.8784314, 0.9254902, 1.0, sRGB IEC61966-2.1)onSurfaceVariant=Color(0.28627452, 0.27058825, 0.30980393, 1.0, sRGB IEC61966-2.1)surfaceTint=Color(0.40392157, 0.3137255, 0.6431373, 1.0, sRGB IEC61966-2.1)inverseSurface=Color(0.19607843, 0.18431373, 0.20784314, 1.0, sRGB IEC61966-2.1)inverseOnSurface=Color(0.9607843, 0.9372549, 0.96862745, 1.0, sRGB IEC61966-2.1)error=Color(0.7019608, 0.14901961, 0.11764706, 1.0, sRGB IEC61966-2.1)onError=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1)errorContainer=Color(0.9764706, 0.87058824, 0.8627451, 1.0, sRGB IEC61966-2.1)onErrorContainer=Color(0.25490198, 0.05490196, 0.043137256, 1.0, sRGB IEC61966-2.1)outline=Color(0.4745098, 0.45490196, 0.49411765, 1.0, sRGB IEC61966-2.1)outlineVariant=Color(0.7921569, 0.76862746, 0.8156863, 1.0, sRGB IEC61966-2.1)scrim=Color(0.0, 0.0, 0.0, 1.0, sRGB IEC61966-2.1)surfaceBright=Color(0.99607843, 0.96862745, 1.0, 1.0, sRGB IEC61966-2.1)surfaceDim=Color(0.87058824, 0.84705883, 0.88235295, 1.0, sRGB IEC61966-2.1)surfaceContainer=Color(0.9529412, 0.92941177, 0.96862745, 1.0, sRGB IEC61966-2.1)surfaceContainerHigh=Color(0.9254902, 0.9019608, 0.9411765, 1.0, sRGB IEC61966-2.1)surfaceContainerHighest=Color(0.9019608, 0.8784314, 0.9137255, 1.0, sRGB IEC61966-2.1)surfaceContainerLow=Color(0.96862745, 0.9490196, 0.98039216, 1.0, sRGB IEC61966-2.1)surfaceContainerLowest=Color(1.0, 1.0, 1.0, 1.0, sRGB IEC61966-2.1))
 */



object GcSpacing {
    val Standard = 16.dp
    val Small = 8.dp
    val XSmall = 4.dp
    val XXSmall = 2.dp
    val Large = 32.dp
    val XLarge = 64.dp
    val XXLarge = 128.dp
    val None = 0.dp
}