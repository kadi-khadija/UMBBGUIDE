package dz.umbb.mobileguide

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.GridView
import android.widget.ListView
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.adapter.FacultyAdapter
import dz.umbb.mobileguide.data.UniversityData

class FacultiesActivity : BaseActivity() {

    private lateinit var listView: ListView
    private lateinit var gridView: GridView

    private var currentMode = ViewMode.LIST

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculties)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        supportActionBar?.title = getString(R.string.faculties)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        listView = findViewById(R.id.listView)
        gridView = findViewById(R.id.gridView)

        val adapter = FacultyAdapter(this, UniversityData.faculties) { faculty ->
            val intent = Intent(this, DepartmentsActivity::class.java)
            intent.putExtra(EXTRA_FACULTY_ID, faculty.id)
            startActivity(intent)
        }

        listView.adapter = adapter
        gridView.adapter = adapter

        currentMode = ViewMode.getMode(this)
        applyViewMode(currentMode)
    }

    private fun applyViewMode(mode: String) {
        currentMode = mode

        if (mode == ViewMode.GRID) {
            listView.visibility = android.view.View.GONE
            gridView.visibility = android.view.View.VISIBLE
        } else {
            listView.visibility = android.view.View.VISIBLE
            gridView.visibility = android.view.View.GONE
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_view_mode, menu)
        return true
    }

    override fun onPrepareOptionsMenu(menu: Menu): Boolean {
        menu.findItem(R.id.action_toggle_view)?.setTitle(
            if (currentMode == ViewMode.LIST) R.string.grid_view else R.string.list_view
        )
        return super.onPrepareOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_toggle_view) {
            val newMode = if (currentMode == ViewMode.LIST) ViewMode.GRID else ViewMode.LIST
            ViewMode.saveMode(this, newMode)
            applyViewMode(newMode)
            invalidateOptionsMenu()
            return true
        }
        if (item.itemId == R.id.action_search) {
            startActivity(Intent(this, SearchActivity::class.java))
            return true
        }
        // action_language is handled in BaseActivity
        return super.onOptionsItemSelected(item)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_FACULTY_ID = "faculty_id"
    }
}
