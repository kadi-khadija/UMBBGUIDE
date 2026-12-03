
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
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.adapter.DepartmentAdapter
import dz.umbb.mobileguide.data.UniversityData

class DepartmentsActivity : AppCompatActivity() {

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

        // Display faculty information
        findViewById<ImageView>(R.id.ivDetailImage)
            .setImageResource(faculty.imageRes)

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

            popupMenu.menu.add("Call")
            popupMenu.menu.add("Send SMS")

            popupMenu.setOnMenuItemClickListener { item ->
                when (item.title.toString()) {
                    "Call" -> {
                        val callIntent = Intent(Intent.ACTION_DIAL)
                        callIntent.data = Uri.parse("tel:${faculty.phone}")
                        startActivity(callIntent)
                    }

                    "Send SMS" -> {
                        val smsIntent = Intent(Intent.ACTION_SENDTO)
                        smsIntent.data = Uri.parse("smsto:${faculty.phone}")
                        startActivity(smsIntent)
                    }
                }
                true
            }

            popupMenu.show()
        }

        // Email: open email application
        findViewById<TextView>(R.id.tvEmail).setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = Uri.parse("mailto:${faculty.email}")
            startActivity(emailIntent)
        }

        // Location: open Maps
        findViewById<TextView>(R.id.tvLocation).setOnClickListener {
            val mapsUri = Uri.parse(
                "geo:${faculty.lat},${faculty.lng}?q=${faculty.lat},${faculty.lng}"
            )

            val mapsIntent = Intent(Intent.ACTION_VIEW, mapsUri)
            startActivity(mapsIntent)
        }

        // Get ListView and GridView
        listView = findViewById(R.id.listView)
        gridView = findViewById(R.id.gridView)

        // Get departments of the selected faculty
        val departments = UniversityData.departmentsOf(facultyId)

        // Create one adapter for both views
        val adapter = DepartmentAdapter(this, departments) { dept ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_TYPE, DetailActivity.TYPE_DEPARTMENT)
            intent.putExtra(DetailActivity.EXTRA_ID, dept.id)
            startActivity(intent)
        }

        listView.adapter = adapter
        gridView.adapter = adapter

        // Restore the previously saved display mode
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
        val toggleItem = menu.findItem(R.id.action_toggle_view)

        toggleItem?.title = if (currentMode == ViewMode.LIST) {
            "Grid View"
        } else {
            "List View"
        }

        return super.onPrepareOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_toggle_view) {

            val newMode = if (currentMode == ViewMode.LIST) {
                ViewMode.GRID
            } else {
                ViewMode.LIST
            }

            ViewMode.saveMode(this, newMode)
            applyViewMode(newMode)

            invalidateOptionsMenu()
            return true
        }

        return super.onOptionsItemSelected(item)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
