package com.therishideveloper.smartbera

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import com.google.android.material.card.MaterialCardView

class Developer : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developer)

        val callMe: MaterialCardView = findViewById(R.id.mycall)
        val linkdin: LinearLayout = findViewById(R.id.linkdin)
        val rowPhone: LinearLayout = findViewById(R.id.rowPhone)
        val rowEmail: LinearLayout = findViewById(R.id.rowEmail)
        val back: ImageView = findViewById(R.id.back_developer)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        callMe.setOnClickListener {
            callPhoneNumber("01840084581")
        }

        rowPhone.setOnClickListener {
            callPhoneNumber("01840084581")
        }

        rowEmail.setOnClickListener {
            runCatching {
                val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:Imran.hossain11681@gmail.com")
                    putExtra(Intent.EXTRA_SUBJECT, "Smart Bera App Feedback")
                }
                startActivity(emailIntent)
            }
        }

        linkdin.setOnClickListener {
            Web_browser.WEBSITE_LINK = "https://sites.google.com/diu.edu.bd/imrandiu681/about-me"
            Web_browser.WEBSITE_TITLE = "Welcome To My Site"
            startActivity(Intent(this, Web_browser::class.java))
        }
    }
}
