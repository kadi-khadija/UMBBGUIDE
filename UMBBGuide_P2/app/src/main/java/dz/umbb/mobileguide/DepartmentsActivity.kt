package dz.umbb.mobileguide

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.GridView
import android.widget.ImageView
import android.widget.ListView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.adapter.DepartmentAdapter
import dz.umbb.mobileguide.data.UniversityData

class DepartmentsActivity : BaseActivity() {

    private var facultyId: Int = -1

    private lateinit var listView: ListView
    private lateinit var gridView: GridView

    private var currentMode = ViewMode.LIST

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_departments)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        facultyId = intent.getIntExtra(FacultiesActivity.EXTRA_FACULTY_ID, -1)

        val faculty = UniversityData.getFaculty(facultyId)

        if (faculty == null) {
            Toast.makeText(this, R.string.error_not_found, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        supportActionBar?.title = faculty.name

        findViewById<ImageView>(R.id.ivDetailImage).setImageResource(faculty.imageRes)
        findViewById<TextView>(R.id.tvDetailName).text = faculty.name
        findViewById<TextView>(R.id.tvDetailDesc).text = faculty.description
        findViewById<TextView>(R.id.tvSpec).text = faculty.specialtiesText
        findViewById<TextView>(R.id.tvPhone).text = faculty.phone
        findViewById<TextView>(R.id.tvEmail).text = faculty.email
        findViewById<TextView>(R.id.tvLocation).text =
            getString(R.string.location_format, faculty.lat, faculty.lng)

        // Phone: show Call / Send SMS menu
        findViewById<TextView>(R.id.tvPhone).setOnClickListener { view ->
            val popupMenu = PopupMenu(this, view)
            popupMenu.menu.add(0, ID_CALL, 0, R.string.call)
            popupMenu.menu.add(0, ID_SMS, 1, R.string.send_sms)

            popupMenu.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    ID_CALL -> startActivity(
                        Intent(Intent.ACTION_DIAL, Uri.parse("tel:${faculty.phone}"))
                    )
                    ID_SMS -> startActivity(
                        Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:${faculty.phone}"))
                    )
                }
                true
            }
            popupMenu.show()
        }

        findViewById<TextView>(R.id.tvEmail).setOnClickListener {
            startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${faculty.email}")))
        }

        findViewById<TextView>(R.id.tvLocation).setOnClickListener {
            val mapsUri = Uri.parse("geo:${faculty.lat},${faculty.lng}?q=${faculty.lat},${faculty.lng}")
            startActivity(Intent(Intent.ACTION_VIEW, mapsUri))
        }

        listView = findViewById(R.id.listView)
        gridView = findViewById(R.id.gridView)

        val departments = UniversityData.departmentsOf(facultyId)

        val adapter = DepartmentAdapter(this, departments) { dept ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_TYPE, DetailActivity.TYPE_DEPARTMENT)
            intent.putExtra(DetailActivity.EXTRA_ID, dept.id)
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
        private const val ID_CALL = 1
        private const val ID_SMS = 2
    }
}
