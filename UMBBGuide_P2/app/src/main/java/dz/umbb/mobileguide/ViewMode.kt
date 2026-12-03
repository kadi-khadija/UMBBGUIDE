package dz.umbb.mobileguide

import android.content.Context

object ViewMode {

    private const val PREFS_NAME = "umbb_guide_preferences"
    private const val KEY_VIEW_MODE = "view_mode"

    const val LIST = "list"
    const val GRID = "grid"

    // Get the saved display mode
    fun getMode(context: Context): String {
        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        return prefs.getString(KEY_VIEW_MODE, LIST) ?: LIST
    }

    // Save the selected display mode
    fun saveMode(context: Context, mode: String) {
        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        prefs.edit()
            .putString(KEY_VIEW_MODE, mode)
            .apply()
    }
}