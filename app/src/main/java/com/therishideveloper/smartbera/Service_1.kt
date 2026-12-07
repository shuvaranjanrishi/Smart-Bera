package com.therishideveloper.smartbera

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class Service_1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service1)

        val news1: CardView = findViewById(R.id.News1)
        val news2: CardView = findViewById(R.id.News2)
        val news3: CardView = findViewById(R.id.News3)
        val news8: CardView = findViewById(R.id.News8)
        val news10: CardView = findViewById(R.id.News10)
        val news5: CardView = findViewById(R.id.firstnews)
        val back1: ImageView = findViewById(R.id.back1)

        back1.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        news1.setOnClickListener {
            openNews("https://www.protidinersangbad.com/", "প্রতিদিনের সংবাদ")
        }
        news2.setOnClickListener {
            openNews("https://www.prothomalo.com/topic/%E0%A6%AC%E0%A7%87%E0%A7%9C%E0%A6%BE", "প্রথম আলো")
        }
        news3.setOnClickListener {
            openNews("https://www.dainikamadershomoy.com/post/347528", "আমাদের সময়")
        }
        news8.setOnClickListener {
            openNews("https://www.bd-pratidin.com/country/2020/10/12/576094", "বাংলাদেশ প্রতিদিন")
        }
        news5.setOnClickListener {
            openNews("https://dailyprothomsangbad24.com/", "প্রথম সংবাদ")
        }
        news10.setOnClickListener {
            openNews("https://www.muktoalo24.com/", "মুক্ত আলোর পথে সত্যের সন্ধান")
        }
    }

    private fun openNews(url: String, title: String) {
        Web_browser.WEBSITE_LINK = url
        Web_browser.WEBSITE_TITLE = title
        startActivity(Intent(this, Web_browser::class.java))
    }
}
