package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class About_app : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about_app)

        val back: ImageView = findViewById(R.id.back_about)
        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}
