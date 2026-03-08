package project.rass1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etWebUrl: EditText
    private lateinit var etEmailAddress: EditText
    private lateinit var etEmailSubject: EditText
    private lateinit var etEmailBody: EditText
    private lateinit var etShareText: EditText
    private lateinit var btnOpenWeb: Button
    private lateinit var btnSendEmail: Button
    private lateinit var btnShareText: Button
    private lateinit var btnDialPhone: Button
    private lateinit var btnOpenMaps: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        etWebUrl = findViewById(R.id.etWebUrl)
        etEmailAddress = findViewById(R.id.etEmailAddress)
        etEmailSubject = findViewById(R.id.etEmailSubject)
        etEmailBody = findViewById(R.id.etEmailBody)
        etShareText = findViewById(R.id.etShareText)
        btnOpenWeb = findViewById(R.id.btnOpenWeb)
        btnSendEmail = findViewById(R.id.btnSendEmail)
        btnShareText = findViewById(R.id.btnShareText)
        btnDialPhone = findViewById(R.id.btnDialPhone)
        btnOpenMaps = findViewById(R.id.btnOpenMaps)

        // Button click listeners
        btnOpenWeb.setOnClickListener { openWebPage() }
        btnSendEmail.setOnClickListener { sendEmail() }
        btnShareText.setOnClickListener { shareText() }
        btnDialPhone.setOnClickListener { dialPhoneNumber() }
        btnOpenMaps.setOnClickListener { openMapLocation() }
    }

    private fun openWebPage() {
        val url = etWebUrl.text.toString().trim()

        if (url.isEmpty()) {
            Toast.makeText(this, "Please enter a URL", Toast.LENGTH_SHORT).show()
            return
        }

        val webUrl = if (!url.startsWith("http://") && !url.startsWith("https://")) {
            "https://$url"
        } else {
            url
        }

        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(webUrl))

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "No browser app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun sendEmail() {
        val emailAddress = etEmailAddress.text.toString().trim()
        val subject = etEmailSubject.text.toString().trim()
        val body = etEmailBody.text.toString().trim()

        if (emailAddress.isEmpty()) {
            Toast.makeText(this, "Please enter an email address", Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun shareText() {
        val textToShare = etShareText.text.toString().trim()

        if (textToShare.isEmpty()) {
            Toast.makeText(this, "Please enter text to share", Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, textToShare)
        }

        startActivity(Intent.createChooser(intent, "Share via"))
    }

    private fun dialPhoneNumber() {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:1234567890")
        }

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "No dialer app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openMapLocation() {
        val geoUri = Uri.parse("geo:0,0?q=1600+Amphitheatre+Parkway,+Mountain+View,+CA")
        val intent = Intent(Intent.ACTION_VIEW, geoUri)

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "No maps app found", Toast.LENGTH_SHORT).show()
        }
    }
}