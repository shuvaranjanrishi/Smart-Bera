package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_4 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service4)

        val ambulence1: LottieAnimationView = findViewById(R.id.Ambulence1)
        val back: ImageView = findViewById(R.id.back4)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        ambulence1.setOnClickListener {
            callPhoneNumber("01317-452581")
        }
    }
}
