package dz.umbb.mobileguide

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.adapter.DepartmentAdapter
import dz.umbb.mobileguide.data.UniversityData


class DepartmentsActivity : AppCompatActivity() {

    private var facultyId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_departments)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Read the faculty id from the Intent extra.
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

        findViewById<TextView>(R.id.tvDetailName).text =
            faculty.name

        findViewById<TextView>(R.id.tvDetailDesc).text =
            faculty.description

        findViewById<TextView>(R.id.tvSpec).text =
            faculty.specialtiesText

        findViewById<TextView>(R.id.tvPhone).text =
            faculty.phone

        findViewById<TextView>(R.id.tvEmail).text =
            faculty.email

        findViewById<TextView>(R.id.tvLocation).text =
            getString(
                R.string.location_format,
                faculty.lat,
                faculty.lng
            )

        val departmentsContainer = findViewById<LinearLayout>(R.id.departmentsContainer)


        val departments = UniversityData.departmentsOf(facultyId)
        val adapter = DepartmentAdapter(this, departments) { dept ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_TYPE, DetailActivity.TYPE_DEPARTMENT)
            intent.putExtra(DetailActivity.EXTRA_ID, dept.id)
            startActivity(intent)
        }

        for (i in 0 until adapter.count) {
            val departmentView =
                adapter.getView(i, null, departmentsContainer)

            departmentsContainer.addView(departmentView)
        }

    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
