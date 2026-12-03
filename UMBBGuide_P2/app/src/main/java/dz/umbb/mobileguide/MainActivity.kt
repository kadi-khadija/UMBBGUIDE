package dz.umbb.mobileguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.net.Uri
import android.widget.PopupMenu
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.app_name)

        // Explicit intent: open the faculties list.
        findViewById<Button>(R.id.btnFaculties).setOnClickListener {
            startActivity(Intent(this, FacultiesActivity::class.java))
        }

        // Phone: show Call / Send SMS menu
        findViewById<TextView>(R.id.tvUniPhone).setOnClickListener {
            val phone = getString(R.string.uni_phone)

            val popupMenu = PopupMenu(this, findViewById(R.id.tvUniPhone))
            popupMenu.menu.add("Call")
            popupMenu.menu.add("Send SMS")

            popupMenu.setOnMenuItemClickListener { item ->
                when (item.title.toString()) {
                    "Call" -> {
                        val callIntent = Intent(Intent.ACTION_DIAL)
                        callIntent.data = Uri.parse("tel:$phone")
                        startActivity(callIntent)
                    }

                    "Send SMS" -> {
                        val smsIntent = Intent(Intent.ACTION_SENDTO)
                        smsIntent.data = Uri.parse("smsto:$phone")
                        startActivity(smsIntent)
                    }
                }
                true
            }

            popupMenu.show()
        }

          // Email: open email application
        findViewById<TextView>(R.id.tvUniEmail).setOnClickListener {
            val email = getString(R.string.uni_email)
            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = Uri.parse("mailto:$email")
            startActivity(emailIntent)
        }

        // Website: open university website in browser
        findViewById<TextView>(R.id.tvUniWebsite).setOnClickListener {
            val website = getString(R.string.uni_website)
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(website))
            startActivity(webIntent)
        }
    }
}
