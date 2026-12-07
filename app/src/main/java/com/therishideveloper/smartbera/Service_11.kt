package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView

class Service_11 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service11)

        val back: ImageView = findViewById(R.id.back11)
        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}
