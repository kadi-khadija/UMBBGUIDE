package dz.umbb.mobileguide

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.adapter.FacultyAdapter
import dz.umbb.mobileguide.data.UniversityData


class FacultiesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faculties)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.faculties)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) //to go back to the home page (main)

        val listView = findViewById<ListView>(R.id.listView)
        val adapter = FacultyAdapter(this, UniversityData.faculties) { faculty ->
            val intent = Intent(this, DepartmentsActivity::class.java)
            intent.putExtra(EXTRA_FACULTY_ID, faculty.id)   // pass the faculty id
            startActivity(intent)
        }
        listView.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_FACULTY_ID = "faculty_id"
    }
}
