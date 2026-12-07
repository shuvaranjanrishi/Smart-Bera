package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_5 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service5)

        val fire1: LottieAnimationView = findViewById(R.id.Fire1)
        val back: ImageView = findViewById(R.id.back5)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        fire1.setOnClickListener {
            callPhoneNumber("01730-002546")
        }
    }
}
