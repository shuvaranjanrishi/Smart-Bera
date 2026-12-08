package com.therishideveloper.smartbera

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import com.google.android.material.card.MaterialCardView

class Developer : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developer)

        val back: ImageView = findViewById(R.id.back_developer)
        val btnSendEmail: MaterialCardView = findViewById(R.id.btnSendEmail)
        val btnCopyEmail: MaterialCardView = findViewById(R.id.btnCopyEmail)

        val cardAppChildrenName: MaterialCardView = findViewById(R.id.cardAppChildrenName)
        val btnInstallApp1: MaterialCardView = findViewById(R.id.btnInstallApp1)
        val cardAppDailyExpense: MaterialCardView = findViewById(R.id.cardAppDailyExpense)
        val btnInstallApp2: MaterialCardView = findViewById(R.id.btnInstallApp2)
        val cardAppDreamHouse: MaterialCardView = findViewById(R.id.cardAppDreamHouse)
        val btnInstallApp3: MaterialCardView = findViewById(R.id.btnInstallApp3)
        val btnViewAllApps: MaterialCardView = findViewById(R.id.btnViewAllApps)

        back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnSendEmail.setOnClickListener {
            runCatching {
                val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$DEVELOPER_EMAIL")
                    putExtra(Intent.EXTRA_SUBJECT, "${getString(R.string.app_name)} Feedback")
                }
                startActivity(emailIntent)
            }
        }

        btnCopyEmail.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Developer Email", DEVELOPER_EMAIL))
            Toast.makeText(this, getString(R.string.developer_email_copied), Toast.LENGTH_SHORT).show()
        }

        cardAppChildrenName.setOnClickListener { openPlayStoreApp(PKG_CHILDREN_NAME) }
        btnInstallApp1.setOnClickListener { openPlayStoreApp(PKG_CHILDREN_NAME) }

        cardAppDailyExpense.setOnClickListener { openPlayStoreApp(PKG_DAILY_EXPENSE) }
        btnInstallApp2.setOnClickListener { openPlayStoreApp(PKG_DAILY_EXPENSE) }

        cardAppDreamHouse.setOnClickListener { openPlayStoreApp(PKG_DREAM_HOUSE) }
        btnInstallApp3.setOnClickListener { openPlayStoreApp(PKG_DREAM_HOUSE) }

        btnViewAllApps.setOnClickListener { openDeveloperPlayStore() }
    }

    private fun openPlayStoreApp(packageName: String) {
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=$packageName")
                )
            )
        } catch (_: ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                )
            )
        }
    }

    private fun openDeveloperPlayStore() {
        try {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://search?q=pub:The+Rishi+Developer")
                )
            )
        } catch (_: ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(DEVELOPER_PLAY_STORE_URL)
                )
            )
        }
    }

    companion object {
        private const val DEVELOPER_EMAIL = "therishideveloper95@gmail.com"
        private const val PKG_CHILDREN_NAME = "com.therishideveloper.children_name"
        private const val PKG_DAILY_EXPENSE = "com.therishideveloper.dailyexpense"
        private const val PKG_DREAM_HOUSE = "com.therishideveloper.dreamhouse"
        private const val DEVELOPER_PLAY_STORE_URL =
            "https://play.google.com/store/apps/developer?id=The+Rishi+Developer"
    }
}
