@file:JvmName("GcThemeKt")
@file:JvmMultifileClass
package club.gepetto.composeutils

import android.content.Context

/**
 * Resets the dark mode theme settings. Deprecated: use isSystemInDarkTheme() instead.
 *
 * @param ctx The android Context.
 */
@Deprecated("Use isSystemInDarkTheme()", level = DeprecationLevel.WARNING)
fun gCresetDarkMode(ctx: Context) {
    // No-op for compatibility
}
