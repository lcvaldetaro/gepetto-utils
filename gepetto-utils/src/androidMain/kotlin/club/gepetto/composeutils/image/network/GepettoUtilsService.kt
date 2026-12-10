package club.gepetto.composeutils.image.network

import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Url

interface GepettoUtilsService {
    /**
     * Downloads a file from the given dynamic URL.
     *
     * @param fileUrl the dynamic URL of the file to download
     * @return a Call reference that downloads the file as a ResponseBody, or null if execution fails
     */
    @GET
    fun downloadFileWithDynamicUrlSync(@Url fileUrl: String?): Call<ResponseBody?>?
}