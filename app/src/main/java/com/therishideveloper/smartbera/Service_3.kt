package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_3 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service3)

        val doner1: LottieAnimationView = findViewById(R.id.Doner1)
        val doner2: LottieAnimationView = findViewById(R.id.Doner2)
        val back: ImageView = findViewById(R.id.back3)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        doner1.setOnClickListener {
            callPhoneNumber("01703-447001")
        }

        doner2.setOnClickListener {
            callPhoneNumber("01772-661139")
        }
    }
}
