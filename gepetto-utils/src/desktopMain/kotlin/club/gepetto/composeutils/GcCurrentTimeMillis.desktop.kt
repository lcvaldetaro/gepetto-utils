package club.gepetto.composeutils

/**
 * Returns the current time in milliseconds on desktop.
 *
 * @return The difference, measured in milliseconds, between the current time and midnight, January 1, 1970 UTC.
 */
actual fun gcCurrentTimeMillis(): Long = System.currentTimeMillis()
