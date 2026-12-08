package com.therishideveloper.smartbera

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.denzcoskun.imageslider.ImageSlider
import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.models.SlideModel
import com.google.android.material.card.MaterialCardView
import com.google.android.material.navigation.NavigationView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class MainActivity : BaseActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toggle: ActionBarDrawerToggle
    private lateinit var imageMenu: ImageView
    private lateinit var tv: TextView
    private lateinit var tvDate: TextView

    private var mBackPressed: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button1: CardView = findViewById(R.id.Button1)
        val button2: CardView = findViewById(R.id.Button2)
        val button3: CardView = findViewById(R.id.Button3)
        val button4: CardView = findViewById(R.id.Button4)
        val button5: CardView = findViewById(R.id.Button5)
        val button6: CardView = findViewById(R.id.Button6)
        val button7: CardView = findViewById(R.id.Button7)
        val button8: CardView = findViewById(R.id.Button8)
        val button9: CardView = findViewById(R.id.Button9)
        val button10: CardView = findViewById(R.id.Button10)
        val button11: CardView = findViewById(R.id.Button11)
        val button12: CardView = findViewById(R.id.Button12)
        val button13: CardView = findViewById(R.id.Button13)
        val button14: CardView = findViewById(R.id.Button14)
        val button15: CardView = findViewById(R.id.Button15)
        val button16: CardView = findViewById(R.id.Button16)
        val button17: CardView = findViewById(R.id.Button17)
        val button18: CardView = findViewById(R.id.Button18)
        val button19: CardView = findViewById(R.id.Button19)
        val button20: CardView = findViewById(R.id.Button20)

        tv = findViewById(R.id.mywidget)
        tv.isSelected = true

        tvDate = findViewById(R.id.tvDate)
        val dateLocale = if (SettingsPrefs.getLanguage(this) == SettingsPrefs.LANG_BANGLA) {
            Locale.forLanguageTag("bn-BD")
        } else {
            Locale.US
        }
        val formatter = SimpleDateFormat("MMMM dd, yyyy", dateLocale).apply {
            timeZone = TimeZone.getDefault()
        }
        tvDate.text = formatter.format(Date())

        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_View)
        imageMenu = findViewById(R.id.imageMenu)

        toggle = ActionBarDrawerToggle(this, drawerLayout, R.string.open, R.string.close)
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        setupDrawerFooter()

        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.Developer -> {
                    val nextActivity = Intent(this, Developer::class.java).apply {
                        putExtra("VAL", 100)
                    }
                    startActivity(nextActivity)
                    drawerLayout.closeDrawers()
                }
                R.id.mAbout -> {
                    val nextActivity = Intent(this, About_app::class.java).apply {
                        putExtra("VAL", 0)
                    }
                    startActivity(nextActivity)
                    drawerLayout.closeDrawers()
                }
                R.id.mRate -> {
                    openPlayStore()
                    drawerLayout.closeDrawers()
                }
                R.id.mShare -> {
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
                    drawerLayout.closeDrawers()
                }
                R.id.mExit -> {
                    AlertDialog.Builder(this)
                        .setIcon(R.drawable.warning)
                        .setTitle(R.string.exit_title)
                        .setMessage(R.string.exit_message)
                        .setPositiveButton(R.string.yes) { _, _ ->
                            val intent = Intent(Intent.ACTION_MAIN).apply {
                                addCategory(Intent.CATEGORY_HOME)
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK
                            }
                            startActivity(intent)
                        }
                        .setNegativeButton(R.string.no, null)
                        .show()
                    drawerLayout.closeDrawers()
                }
            }
            false
        }

        imageMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        val imageSlider: ImageSlider = findViewById(R.id.image_slider)
        val imageList = arrayListOf(
            SlideModel(R.drawable.magura1, ScaleTypes.FIT),
            SlideModel(R.drawable.magura2, ScaleTypes.FIT),
            SlideModel(R.drawable.magura3, ScaleTypes.FIT),
            SlideModel(R.drawable.magura4, ScaleTypes.FIT),
            SlideModel(R.drawable.magura5, ScaleTypes.FIT),
            SlideModel(R.drawable.magura6, ScaleTypes.FIT)
        )
        imageSlider.setImageList(imageList)

        button1.setOnClickListener { startActivity(Intent(this, Service_1::class.java)) }
        button2.setOnClickListener { startActivity(Intent(this, Service_2::class.java)) }
        button3.setOnClickListener { startActivity(Intent(this, Service_3::class.java)) }
        button4.setOnClickListener { startActivity(Intent(this, Service_4::class.java)) }
        button5.setOnClickListener { startActivity(Intent(this, Doctor_list::class.java)) }
        button6.setOnClickListener { startActivity(Intent(this, Service_5::class.java)) }
        button7.setOnClickListener { startActivity(Intent(this, Service_6::class.java)) }
        button8.setOnClickListener { startActivity(Intent(this, Service_7::class.java)) }
        button9.setOnClickListener {
            Toast.makeText(this, getString(R.string.coming_soon), Toast.LENGTH_LONG).show()
        }
        button10.setOnClickListener { startActivity(Intent(this, Service_9::class.java)) }
        button11.setOnClickListener { startActivity(Intent(this, Service_10::class.java)) }
        button12.setOnClickListener { startActivity(Intent(this, Service_11::class.java)) }
        button13.setOnClickListener {
            openWeb("https://www.foodpanda.com.bd/city/pabna", getString(R.string.service_restaurant))
        }
        button14.setOnClickListener {
            openWeb("https://www.shohoz.com/bus-tickets", getString(R.string.service_bus))
        }
        button15.setOnClickListener {
            Toast.makeText(this, getString(R.string.coming_soon), Toast.LENGTH_LONG).show()
        }
        button16.setOnClickListener { startActivity(Intent(this, Service_12::class.java)) }
        button17.setOnClickListener {
            openWeb("https://bera.pabna.gov.bd/", getString(R.string.web_places_title))
        }
        button18.setOnClickListener {
            openWeb("https://www.facebook.com/groups/189051940792725/", "Flat Booking.com")
        }
        button19.setOnClickListener {
            openWeb("https://razibofficial.blogspot.com/?m=1", getString(R.string.service_update_news))
        }
        button20.setOnClickListener {
            openWeb("https://www.facebook.com/groups/192841586705079", getString(R.string.service_jobs))
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                    return
                }
                if (mBackPressed + TIME_INTERVAL > System.currentTimeMillis()) {
                    val intent = Intent(Intent.ACTION_MAIN).apply {
                        addCategory(Intent.CATEGORY_HOME)
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    }
                    startActivity(intent)
                } else {
                    Toast.makeText(baseContext, getString(R.string.press_again_exit), Toast.LENGTH_SHORT).show()
                }
                mBackPressed = System.currentTimeMillis()
            }
        })
    }

    private fun setupDrawerFooter() {
        val btnToggleLanguage: MaterialCardView = findViewById(R.id.btnToggleLanguage)
        val tvLanguageToggle: TextView = findViewById(R.id.tvLanguageToggle)
        val tvDrawerAppVersion: TextView = findViewById(R.id.tvDrawerAppVersion)
        val btnToggleTheme: MaterialCardView = findViewById(R.id.btnToggleTheme)
        val ivThemeIcon: ImageView = findViewById(R.id.ivThemeIcon)
        val tvThemeToggle: TextView = findViewById(R.id.tvThemeToggle)

        tvDrawerAppVersion.text = "v${getAppVersionName()}"

        val currentLang = SettingsPrefs.getLanguage(this)
        tvLanguageToggle.text = if (currentLang == SettingsPrefs.LANG_BANGLA) "বাংলা" else "EN"

        val isDark = SettingsPrefs.isDarkMode(this)
        ivThemeIcon.setImageResource(if (isDark) R.drawable.ic_dark_mode else R.drawable.ic_light_mode)
        tvThemeToggle.text = getString(if (isDark) R.string.theme_dark_label else R.string.theme_light_label)

        btnToggleLanguage.setOnClickListener {
            val nextLang = if (SettingsPrefs.getLanguage(this) == SettingsPrefs.LANG_BANGLA) {
                SettingsPrefs.LANG_ENGLISH
            } else {
                SettingsPrefs.LANG_BANGLA
            }
            SettingsPrefs.setLanguage(this, nextLang)
            recreate()
        }

        btnToggleTheme.setOnClickListener {
            val nextDark = !SettingsPrefs.isDarkMode(this)
            SettingsPrefs.setDarkMode(this, nextDark)
        }
    }

    private fun openPlayStore() {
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

    private fun openWeb(url: String, title: String) {
        Web_browser.WEBSITE_LINK = url
        Web_browser.WEBSITE_TITLE = title
        startActivity(Intent(this, Web_browser::class.java))
    }

    companion object {
        private const val TIME_INTERVAL = 2000
        private const val PLAY_STORE_URL =
            "https://play.google.com/store/apps/details?id=com.therishideveloper.smartbera"
    }
}
