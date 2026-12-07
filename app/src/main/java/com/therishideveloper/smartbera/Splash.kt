package com.therishideveloper.smartbera

import android.content.Intent
import android.os.Bundle
import android.view.Window
import android.view.WindowManager
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.ProgressBar

class Splash : BaseActivity() {

    override val useLightStatusBar: Boolean
        get() = !isNightModeActive()

    private lateinit var progressBar: ProgressBar
    private lateinit var logo: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestWindowFeature(Window.FEATURE_NO_TITLE)
        @Suppress("DEPRECATION")
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )

        setContentView(R.layout.activity_splash)

        progressBar = findViewById(R.id.pro)
        logo = findViewById(R.id.b_logo)

        val animation = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        logo.startAnimation(animation)

        Thread {
            doWork()
            startApp()
        }.start()
    }

    private fun doWork() {
        for (progress in 30..100 step 30) {
            try {
                Thread.sleep(1000)
                runOnUiThread {
                    progressBar.progress = progress
                }
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }
    }

    private fun startApp() {
        val myIntent = Intent(this, MainActivity::class.java)
        startActivity(myIntent)
        finish()
    }
}
