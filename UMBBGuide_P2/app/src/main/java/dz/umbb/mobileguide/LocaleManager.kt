package dz.umbb.mobileguide


import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LocaleManager {

    private const val PREFS_NAME = "umbb_guide_preferences"
    private const val KEY_LANGUAGE = "app_language"

    const val EN = "en"
    const val AR = "ar"

    fun getLanguage(context: Context): String =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LANGUAGE, EN) ?: EN

    fun setLanguage(context: Context, language: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY_LANGUAGE, language).apply()
    }

    // Returns a Context whose resources use the saved language (and RTL for Arabic)
    fun wrap(base: Context): Context {
        val locale = Locale.forLanguageTag(getLanguage(base))
        Locale.setDefault(locale)
        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        return base.createConfigurationContext(config)
    }
}
