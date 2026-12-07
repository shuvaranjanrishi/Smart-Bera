package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_7 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service7)

        val police1: LottieAnimationView = findViewById(R.id.police1)
        val back: ImageView = findViewById(R.id.back7)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        police1.setOnClickListener {
            callPhoneNumber("01713-374023")
        }
    }
}
