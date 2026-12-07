package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_2 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service2)

        val hospital1: LottieAnimationView = findViewById(R.id.Hospital1)
        val back2: ImageView = findViewById(R.id.back2)

        back2.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        hospital1.setOnClickListener {
            callPhoneNumber("01712-986566")
        }
    }
}
