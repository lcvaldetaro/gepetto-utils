package club.gepetto.composeutils.image.network

import android.content.Context
import club.gepetto.composeutils.image.gCcacheFolder
import club.gepetto.composeutils.image.gCurlForImagesStorage
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import java.io.File
import kotlin.io.writeBytes
import kotlin.jvm.java

object GepettoUtilsNetwork {
    private lateinit var okHttpClient : OkHttpClient
    private var okhttpInitialized = false

    /**
     * Downloads a file from the given baseUrl/filename and stores it in the specified directory.
     *
     * @param ctx the Context used to configure the client
     * @param filename the name of the file to download
     * @param baseUrl the base URL for downloading the file
     * @param directory the directory path where the file should be saved
     * @param forceOption if true, build retrofits client without cache
     * @param cleanOption if true, evict cache when initializing client
     * @param onError callback invoked when download fails with the HTTP status code or -1
     * @param onSuccess callback invoked when download succeeds with status code and bytes
     */
    fun getFile(
        ctx: Context,
        filename: String,
        baseUrl: String = gCurlForImagesStorage,
        directory: String = gCcacheFolder,
        forceOption: Boolean = false,
        cleanOption: Boolean = false,
        onError: (Int) -> Unit = {},
        onSuccess: (Int, ByteArray) -> Unit,
    ) {
        val url = "$baseUrl$filename"
        // TODO generate filename, based on URL
        // TODO check if that filename exists, if there, return the content on onSuccess(), otherwise continue

        val service = buildRequest(
            ctx = ctx,
            forceOption = forceOption,
            cleanOption = cleanOption,
            baseUrl = baseUrl,
        ).create(GepettoUtilsService::class.java)

        service.downloadFileWithDynamicUrlSync(url)?.enqueue(object : Callback<ResponseBody?> {
            override fun onResponse(call: Call<ResponseBody?>, response: Response<ResponseBody?>) {
                if (response.code() == 200) {
                    val responseData = response.body()
                    if (responseData != null) {
                        val responseBytes = responseData.bytes()
                        // TODO here we use the filename created above
                        val fileHandle = File(File(directory), filename)
                        fileHandle.writeBytes(responseBytes)
                        onSuccess(response.code(), responseBytes)
                    }
                    else {
                        onError(response.code())
                    }
                } else {
                    onError(response.code())
                }
            }
            override fun onFailure(call: Call<ResponseBody?>, t: Throwable) {
                onError(-1)
            }
        })
    }

    /**
     * Initializes the OkHttpClient with caching capabilities.
     *
     * @param ctx the Context to obtain cache directory
     * @param cacheSize the maximum size of the cache in bytes
     * @param cleanOption if true, evicts all cached responses
     */
    private fun initOkHttp (
        ctx: Context?,
        cacheSize : Long = 32 * 1024 * 1024, // 32 Megs
        cleanOption: Boolean = false
    ) {
        // Initialize okHttp with cache
        val cache = Cache(ctx!!.cacheDir, cacheSize)
        if (cleanOption && okhttpInitialized)
            cache.evictAll()
        okHttpClient = OkHttpClient.Builder().cache(cache).build()
        okhttpInitialized = true
    }

    /**
     * Builds and returns a Retrofit instance configured with the specified base URL.
     *
     * @param ctx the Context used for initializing network client
     * @param forceOption if true, does not configure OkHttpClient on Retrofit builder
     * @param cleanOption if true, clears the OkHttpClient cache
     * @param baseUrl the base URL of the Retrofit service
     * @return the configured Retrofit instance
     */
    private fun buildRequest (
        ctx: Context,
        forceOption : Boolean = true,
        cleanOption: Boolean = false,
        baseUrl: String,
    ) : Retrofit {
        val networkJson = Json { ignoreUnknownKeys = true }

        if (cleanOption || !okhttpInitialized)
            initOkHttp(ctx = ctx, cleanOption = true)

        return if (forceOption)
            Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(networkJson.asConverterFactory("application/json".toMediaType())) // should add it at last
                .build()
            else
            Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(networkJson.asConverterFactory("application/json".toMediaType())) // should add it at last
                .build()
    }
}