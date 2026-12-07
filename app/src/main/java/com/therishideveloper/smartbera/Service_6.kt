package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_6 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service6)

        val helpNumbers = listOf(
            R.id.Help1 to "999",
            R.id.Help2 to "16575",
            R.id.Help3 to "109",
            R.id.Help4 to "1098",
            R.id.Help5 to "333",
            R.id.Help6 to "106",
            R.id.Help7 to "16430",
            R.id.Help8 to "1090",
            R.id.Help9 to "16122"
        )

        val back: ImageView = findViewById(R.id.back6)
        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        helpNumbers.forEach { (viewId, number) ->
            findViewById<LottieAnimationView>(viewId).setOnClickListener {
                callPhoneNumber(number)
            }
        }
    }
}
