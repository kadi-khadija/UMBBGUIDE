package dz.umbb.mobileguide



import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.widget.Button
import android.widget.PopupMenu
import android.widget.TextView
import androidx.appcompat.widget.Toolbar

class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.app_name)

        findViewById<Button>(R.id.btnFaculties).setOnClickListener {
            startActivity(Intent(this, FacultiesActivity::class.java))
        }

        // Phone: show Call / Send SMS menu
        findViewById<TextView>(R.id.tvUniPhone).setOnClickListener {
            val phone = getString(R.string.uni_phone)
            val popupMenu = PopupMenu(this, findViewById(R.id.tvUniPhone))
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

        findViewById<TextView>(R.id.tvUniEmail).setOnClickListener {
            val email = getString(R.string.uni_email)
            startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")))
        }

        findViewById<TextView>(R.id.tvUniWebsite).setOnClickListener {
            val website = getString(R.string.uni_website)
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(website)))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    companion object {
        private const val ID_CALL = 1
        private const val ID_SMS = 2
    }
}
