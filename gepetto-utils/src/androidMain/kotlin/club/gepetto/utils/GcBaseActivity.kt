package club.gepetto.utils

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

open class GcBaseActivity : AppCompatActivity() {
    var isActivityRecreated = false
    companion object {
        var currentActivity: GcBaseActivity? = null
    }

    /**
     * Called when the activity is starting. Enables edge-to-edge support, updates currentActivity,
     * and sets isActivityRecreated.
     *
     * @param savedInstanceState if the activity is being re-initialized after previously being shut down then this Bundle contains the data it most recently supplied
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        currentActivity = this
        isActivityRecreated = savedInstanceState != null
    }
}