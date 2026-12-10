package club.gepetto.composeutils.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

import club.gepetto.composeutils.PlatformFile

@Serializable
data class GcNotes(
    val title: String = "",
    val text: String = " \n",
) {
    /**
     * Serializes this [GcNotes] object to a JSON string representation.
     *
     * @return The JSON string representing this object.
     */
    fun toJson() : String {
        return Json.encodeToString(this)
    }

    /**
     * Saves this [GcNotes] object to the specified file in the given folder.
     *
     * @param folder The parent folder where the file will be saved.
     * @param filename The name of the file to save the data in.
     */
    fun save(folder: String = "./", filename: String) {
        try {
            val savedDataFile = PlatformFile(folder, filename)
            val jsonStr = this.toJson()
            savedDataFile.writeText(jsonStr)
        }
        catch (e: Exception) {
            e.printStackTrace()
        }
    }

    companion object {
        /**
         * Deserializes a JSON string back into a [GcNotes] object.
         *
         * @param jsonStr The JSON string to deserialize.
         * @return The deserialized [GcNotes] object, or null if deserialization failed.
         */
       fun fromJson (jsonStr: String) : club.gepetto.composeutils.models.GcNotes? {
           var result : club.gepetto.composeutils.models.GcNotes? = null
           try {
               val gcNotes = Json.decodeFromString<club.gepetto.composeutils.models.GcNotes>(jsonStr)
               result = gcNotes
           }
           catch (e: Exception) {
           }
           return result
       }

        /**
         * Restores a [GcNotes] object from the specified file, or returns a default instance if restoring fails.
         *
         * @param folder The parent folder where the file is located.
         * @param filename The name of the file to read.
         * @return The restored [GcNotes] object or a new default instance.
         */
        fun restore(folder: String = "./", filename: String) : club.gepetto.composeutils.models.GcNotes {
            var result: club.gepetto.composeutils.models.GcNotes? = null
            val notes = PlatformFile(folder, filename)

            if (notes.exists()) {
                try {
                    result =
                        club.gepetto.composeutils.models.GcNotes.Companion.fromJson(notes.readText())
                }
                catch (e: Exception) {
                    result = null
                }
            }

            if (result == null)
            else
                return result

            return (club.gepetto.composeutils.models.GcNotes())
        }
   }
}