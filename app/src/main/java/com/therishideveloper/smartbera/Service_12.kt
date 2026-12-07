package com.therishideveloper.smartbera

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class Service_12 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service12)

        val esebaItems = listOf(
            Triple(R.id.Eseba1, "https://services.nidw.gov.bd/nid-pub/register-account", "NID নতুন নিবন্ধনের জন্য আবেদন"),
            Triple(R.id.Eseba2, "https://eboardresults.com/v2/home", "Education Board Result"),
            Triple(R.id.Eseba3, "https://www.epassport.gov.bd/landing", "Welcome to Bangladesh e-Passport Portal"),
            Triple(R.id.Eseba4, "https://bdris.gov.bd/br/application", "নতুন জন্ম নিবন্ধনের জন্য আবেদন"),
            Triple(R.id.Eseba5, "https://everify.bdris.gov.bd/", "জন্ম নিবন্ধন তথ্য অনুসন্ধান"),
            Triple(R.id.Eseba6, "https://bdris.gov.bd/br/correction", "জন্ম তথ্য সংশোধনের জন্য আবেদন"),
            Triple(R.id.Eseba7, "https://www.daraz.com.bd/", "Daraz Online Shopping")
        )

        val back: ImageView = findViewById(R.id.back12)
        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        esebaItems.forEach { (viewId, url, title) ->
            findViewById<CardView>(viewId).setOnClickListener {
                Web_browser.WEBSITE_LINK = url
                Web_browser.WEBSITE_TITLE = title
                startActivity(Intent(this, Web_browser::class.java))
            }
        }
    }
}
