package dz.umbb.mobileguide

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import dz.umbb.mobileguide.data.UniversityData

class DetailActivity : BaseActivity() {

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
            showPhoneMenu(findViewById<TextView>(R.id.tvPhone).text.toString())
        }

        findViewById<TextView>(R.id.tvEmail).setOnClickListener {
            openEmail(findViewById<TextView>(R.id.tvEmail).text.toString())
        }

        findViewById<TextView>(R.id.tvLocation).setOnClickListener {
            if (type == TYPE_FACULTY) {
                UniversityData.getFaculty(id)?.let { openMaps(it.lat, it.lng) }
            } else {
                UniversityData.getDepartment(id)?.let { openMaps(it.lat, it.lng) }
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
        popupMenu.menu.add(0, ID_CALL, 0, R.string.call)
        popupMenu.menu.add(0, ID_SMS, 1, R.string.send_sms)

        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                ID_CALL -> startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
                ID_SMS -> startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$phone")))
            }
            true
        }
        popupMenu.show()
    }

    private fun openEmail(email: String) {
        startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")))
    }

    private fun openMaps(lat: Double, lng: Double) {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:$lat,$lng?q=$lat,$lng")))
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
        private const val ID_CALL = 1
        private const val ID_SMS = 2
    }
}
