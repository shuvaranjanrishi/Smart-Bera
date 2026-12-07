package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Doctor_list : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_list)

        val doctor1: LottieAnimationView = findViewById(R.id.doctor1)
        val doctor2: LottieAnimationView = findViewById(R.id.doctor2)
        val back: ImageView = findViewById(R.id.back4)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        doctor1.setOnClickListener {
            callPhoneNumber("01816-648044")
        }

        doctor2.setOnClickListener {
            callPhoneNumber("01711-102640")
        }
    }
}
