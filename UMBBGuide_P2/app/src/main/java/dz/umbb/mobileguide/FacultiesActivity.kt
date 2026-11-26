package dz.umbb.mobileguide

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.adapter.FacultyAdapter
import dz.umbb.mobileguide.data.UniversityData

/**
 *  - ListView + setAdapter
 *  - the adapter builds each row (image + name + short desc + specialties)
 */
class FacultiesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculties)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.faculties)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val listView = findViewById<ListView>(R.id.listView)

        // Build the adapter
        val adapter = FacultyAdapter(this, UniversityData.faculties) { faculty ->
            Toast.makeText(this, faculty.name, Toast.LENGTH_SHORT).show()
        }
        listView.adapter = adapter
    }


    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
