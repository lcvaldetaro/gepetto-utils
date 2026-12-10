package club.gepetto.composeutils

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig

/**
 * Creates a platform-specific Ktor HttpClient instance.
 *
 * @param block Optional configuration block for the Ktor client.
 * @return The configured Ktor HttpClient instance.
 */
expect fun createPlatformHttpClient(block: HttpClientConfig<*>.() -> Unit = {}): HttpClient
