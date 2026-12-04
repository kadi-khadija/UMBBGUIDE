package dz.umbb.mobileguide

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import dz.umbb.mobileguide.data.UniversityData

open class BaseActivity : AppCompatActivity() {

    private var createdLanguage = ""

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleManager.wrap(newBase))
    }

    // Keeps our locale when AppCompat applies its own configuration
    override fun applyOverrideConfiguration(overrideConfiguration: Configuration?) {
        if (overrideConfiguration != null) {
            val uiMode = overrideConfiguration.uiMode
            overrideConfiguration.setTo(baseContext.resources.configuration)
            overrideConfiguration.uiMode = uiMode
        }
        super.applyOverrideConfiguration(overrideConfiguration)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createdLanguage = LocaleManager.getLanguage(this)
        // Rebuild faculties/departments in the current language
        UniversityData.load(this)
    }

    // Screens left in the back stack refresh when the language changed elsewhere
    override fun onResume() {
        super.onResume()
        if (LocaleManager.getLanguage(this) != createdLanguage) recreate()
    }

    // Handles the language menu item for every activity that has it
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_language) {
            val newLang =
                if (LocaleManager.getLanguage(this) == LocaleManager.AR) LocaleManager.EN
                else LocaleManager.AR
            LocaleManager.setLanguage(this, newLang)
            recreate()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
