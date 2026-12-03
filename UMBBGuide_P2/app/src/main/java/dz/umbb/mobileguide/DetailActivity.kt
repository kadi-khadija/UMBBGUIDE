package dz.umbb.mobileguide

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.data.UniversityData
import android.content.Intent
import android.net.Uri
import android.widget.PopupMenu

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val type = intent.getStringExtra(EXTRA_TYPE) ?: TYPE_DEPARTMENT
        val id = intent.getIntExtra(EXTRA_ID, -1)
        if (type == TYPE_FACULTY) bindFaculty(id) else bindDepartment(id)

        findViewById<TextView>(R.id.tvPhone).setOnClickListener {
            val phone = findViewById<TextView>(R.id.tvPhone).text.toString()
            showPhoneMenu(phone)
        }

        findViewById<TextView>(R.id.tvEmail).setOnClickListener {
            val email = findViewById<TextView>(R.id.tvEmail).text.toString()
            openEmail(email)
        }

        findViewById<TextView>(R.id.tvLocation).setOnClickListener {
            val type = intent.getStringExtra(EXTRA_TYPE) ?: TYPE_DEPARTMENT
            val id = intent.getIntExtra(EXTRA_ID, -1)

            if (type == TYPE_FACULTY) {
                val faculty = UniversityData.getFaculty(id)
                faculty?.let { openMaps(it.lat, it.lng) }
            } else {
                val department = UniversityData.getDepartment(id)
                department?.let { openMaps(it.lat, it.lng) }
            }
        }
    }

    private fun bindFaculty(id: Int) {
        val f = UniversityData.getFaculty(id) ?: return notFound()
        supportActionBar?.title = f.name
        findViewById<ImageView>(R.id.ivDetailImage).setImageResource(f.imageRes)
        findViewById<TextView>(R.id.tvDetailName).text = f.name
        findViewById<TextView>(R.id.tvDetailDesc).text = f.description
        findViewById<View>(R.id.specSection).visibility = View.VISIBLE
        findViewById<TextView>(R.id.tvSpec).text = f.specialtiesText
        findViewById<TextView>(R.id.tvPhone).text = f.phone
        findViewById<TextView>(R.id.tvEmail).text = f.email
        findViewById<TextView>(R.id.tvLocation).text = getString(R.string.location_format, f.lat, f.lng)
    }

    private fun bindDepartment(id: Int) {
        val d = UniversityData.getDepartment(id) ?: return notFound()
        supportActionBar?.title = d.name
        findViewById<ImageView>(R.id.ivDetailImage).setImageResource(d.imageRes)
        findViewById<TextView>(R.id.tvDetailName).text = d.name
        findViewById<TextView>(R.id.tvDetailDesc).text = d.description
        findViewById<View>(R.id.specSection).visibility = View.GONE
        findViewById<TextView>(R.id.tvPhone).text = d.phone
        findViewById<TextView>(R.id.tvEmail).text = d.email
        findViewById<TextView>(R.id.tvLocation).text = getString(R.string.location_format, d.lat, d.lng)
    }

    private fun showPhoneMenu(phone: String) {
        val popupMenu = PopupMenu(this, findViewById(R.id.tvPhone))

        popupMenu.menu.add("call")
        popupMenu.menu.add("Send SMS")

        popupMenu.setOnMenuItemClickListener { item ->
            when (item.title.toString()) {
                "call" -> {
                    val intent = Intent(Intent.ACTION_DIAL)
                    intent.data = Uri.parse("tel:$phone")
                    startActivity(intent)
                }

                "Send SMS" -> {
                    val intent = Intent(Intent.ACTION_SENDTO)
                    intent.data = Uri.parse("smsto:$phone")
                    startActivity(intent)
                }
            }
            true
        }

        popupMenu.show()
    }

    private fun openEmail(email: String) {
        val intent = Intent(Intent.ACTION_SENDTO)
        intent.data = Uri.parse("mailto:$email")
        startActivity(intent)
    }

    private fun openMaps(lat: Double, lng: Double) {
        val uri = Uri.parse("geo:$lat,$lng?q=$lat,$lng")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        startActivity(intent)
    }

    private fun notFound() {
        Toast.makeText(this, R.string.error_not_found, Toast.LENGTH_SHORT).show()
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_TYPE = "type"
        const val EXTRA_ID = "id"
        const val TYPE_FACULTY = "faculty"
        const val TYPE_DEPARTMENT = "department"
    }
}
