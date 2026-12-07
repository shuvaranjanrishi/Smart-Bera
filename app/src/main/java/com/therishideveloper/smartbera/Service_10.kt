package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_10 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service10)

        val polli1: LottieAnimationView = findViewById(R.id.polli1)
        val back: ImageView = findViewById(R.id.back10)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        polli1.setOnClickListener {
            callPhoneNumber("01769-401720")
        }
    }
}
