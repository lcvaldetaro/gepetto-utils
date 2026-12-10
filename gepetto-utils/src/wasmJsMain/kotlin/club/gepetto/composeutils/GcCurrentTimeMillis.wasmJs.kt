@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)
package club.gepetto.composeutils

@kotlin.JsFun("() => Date.now()")
/**
 * JavaScript interop helper to retrieve the current date/time value from JS Date.now().
 *
 * @return The current timestamp value as a Double.
 */
private external fun dateNow(): Double

/**
 * Returns the current time in milliseconds on wasmJs.
 *
 * @return The difference, measured in milliseconds, between the current time and midnight, January 1, 1970 UTC.
 */
actual fun gcCurrentTimeMillis(): Long = dateNow().toLong()
