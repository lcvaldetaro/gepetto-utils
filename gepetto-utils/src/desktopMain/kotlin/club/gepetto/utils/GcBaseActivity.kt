package club.gepetto.utils

open class GcBaseActivity {
    var isActivityRecreated = false
    companion object {
        var currentActivity: GcBaseActivity? = null
    }
}
