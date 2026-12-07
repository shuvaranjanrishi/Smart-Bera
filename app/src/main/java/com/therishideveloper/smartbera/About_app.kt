package com.therishideveloper.smartbera

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.google.android.material.card.MaterialCardView

class About_app : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about_app)

        val back: ImageView = findViewById(R.id.back_about)
        val tvAppVersion: TextView = findViewById(R.id.tvAppVersion)
        val btnRateApp: MaterialCardView = findViewById(R.id.btnRateApp)
        val btnShareApp: MaterialCardView = findViewById(R.id.btnShareApp)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val versionName = getAppVersionName()
        tvAppVersion.text = getString(R.string.version_format, versionName)

        btnRateApp.setOnClickListener {
            try {
                startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("market://details?id=com.therishideveloper.smartbera")
                    )
                )
            } catch (_: ActivityNotFoundException) {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(PLAY_STORE_URL)))
            }
        }

        btnShareApp.setOnClickListener {
            try {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name))
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "\n${getString(R.string.share_text_prefix)}\n$PLAY_STORE_URL\n"
                    )
                }
                startActivity(Intent.createChooser(shareIntent, getString(R.string.btn_share_app)))
            } catch (_: Exception) {
            }
        }
    }

    companion object {
        private const val PLAY_STORE_URL =
            "https://play.google.com/store/apps/details?id=com.therishideveloper.smartbera"
    }
}
