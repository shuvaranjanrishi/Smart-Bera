package com.therishideveloper.smartbera

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.cardview.widget.CardView

class Developer : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developer)

        val callMe: CardView = findViewById(R.id.mycall)
        val linkdin: CardView = findViewById(R.id.linkdin)
        val back: ImageView = findViewById(R.id.back_developer)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        callMe.setOnClickListener {
            callPhoneNumber("01840084581")
        }

        linkdin.setOnClickListener {
            Web_browser.WEBSITE_LINK = "https://sites.google.com/diu.edu.bd/imrandiu681/about-me"
            Web_browser.WEBSITE_TITLE = "Welcome To My Site"
            startActivity(Intent(this, Web_browser::class.java))
        }
    }
}
