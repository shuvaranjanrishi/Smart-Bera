package com.therishideveloper.smartbera

import android.os.Bundle
import android.widget.ImageView
import com.airbnb.lottie.LottieAnimationView

class Service_9 : BaseCallActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service9)

        val journalistNumbers = listOf(
            R.id.journalist1 to "01712-235827",
            R.id.journalist2 to "01716-416055",
            R.id.journalist3 to "01760-333214",
            R.id.journalist4 to "01728-343748"
        )

        val back: ImageView = findViewById(R.id.back9)
        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        journalistNumbers.forEach { (viewId, number) ->
            findViewById<LottieAnimationView>(viewId).setOnClickListener {
                callPhoneNumber(number)
            }
        }
    }
}
