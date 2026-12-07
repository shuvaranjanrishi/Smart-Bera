package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_8 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service8)

        val lawyer1: LottieAnimationView = findViewById(R.id.lawyer1)
        val lawyer2: LottieAnimationView = findViewById(R.id.lawyer2)
        val back: ImageView = findViewById(R.id.back8)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        lawyer1.setOnClickListener {
            callPhoneNumber("01")
        }

        lawyer2.setOnClickListener {
            callPhoneNumber("01")
        }
    }
}
