package com.therishideveloper.smartbera

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.view.animation.AnimationUtils
import android.webkit.CookieManager
import android.webkit.URLUtil
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.airbnb.lottie.LottieAnimationView

class Web_browser : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var layNonet: LinearLayout
    private lateinit var progressBar: LottieAnimationView
    private lateinit var layRoot: LinearLayout
    private lateinit var imgBack: ImageView
    private lateinit var webTitle: TextView

    companion object {
        var WEBSITE_LINK: String = ""
        var WEBSITE_TITLE: String = ""

        fun isNetworkAvailable(context: Context): Boolean {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val network = connectivityManager.activeNetwork ?: return false
            val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
            return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_web_browser)

        progressBar = findViewById(R.id.progressBar)
        layRoot = findViewById(R.id.layRoot)
        layNonet = findViewById(R.id.layNonet)
        imgBack = findViewById(R.id.imgBack)
        webTitle = findViewById(R.id.webTitile)
        AnimationUtils.loadAnimation(this, R.anim.middle_to_top)

        webView = WebView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
            fitsSystemWindows = false
            isVerticalScrollBarEnabled = false
            setPadding(15, 15, 15, 15)
        }
        layRoot.addView(webView)

        webView.settings.apply {
            loadsImagesAutomatically = true
            javaScriptEnabled = true
            allowFileAccess = true
            loadWithOverviewMode = true
            useWideViewPort = true
            blockNetworkLoads = false
            mediaPlaybackRequiresUserGesture = false
            domStorageEnabled = true
            cacheMode = WebSettings.LOAD_CACHE_ELSE_NETWORK
            userAgentString = getString(R.string.app_name)
        }

        webView.webViewClient = HelloWebViewClient()
        webView.webChromeClient = ChromeClient()
        webView.loadUrl(WEBSITE_LINK)

        if (!isNetworkAvailable(this)) {
            webView.visibility = View.GONE
            layNonet.visibility = View.VISIBLE
        } else {
            webView.visibility = View.VISIBLE
            layNonet.visibility = View.GONE
        }

        webTitle.text = WEBSITE_TITLE
        imgBack.setOnClickListener { finish() }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private class HelloWebViewClient : WebViewClient() {
        override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
            view.loadUrl(request.url.toString())
            return true
        }
    }

    private inner class ChromeClient : WebChromeClient() {
        private var customView: View? = null
        private var customViewCallback: CustomViewCallback? = null
        private var originalOrientation: Int = 0
        private var originalSystemUiVisibility: Int = 0

        override fun onProgressChanged(view: WebView?, newProgress: Int) {
            super.onProgressChanged(view, newProgress)
            progressBar.visibility = if (newProgress >= 100) View.GONE else View.VISIBLE
        }

        override fun getDefaultVideoPoster(): Bitmap? {
            if (customView == null) return null
            return runCatching {
                BitmapFactory.decodeResource(applicationContext.resources, 2130837573)
            }.getOrNull()
        }

        @Suppress("DEPRECATION")
        override fun onHideCustomView() {
            (window.decorView as FrameLayout).removeView(customView)
            customView = null
            window.decorView.systemUiVisibility = originalSystemUiVisibility
            requestedOrientation = originalOrientation
            customViewCallback?.onCustomViewHidden()
            customViewCallback = null
        }

        @Suppress("DEPRECATION")
        override fun onShowCustomView(paramView: View?, paramCustomViewCallback: CustomViewCallback?) {
            if (customView != null) {
                onHideCustomView()
                return
            }
            customView = paramView
            originalSystemUiVisibility = window.decorView.systemUiVisibility
            originalOrientation = requestedOrientation
            customViewCallback = paramCustomViewCallback
            (window.decorView as FrameLayout).addView(
                customView,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
            )
            window.decorView.systemUiVisibility = 3846 or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        }
    }

    fun downloadDialog(
        url: String,
        userAgent: String,
        contentDisposition: String?,
        mimetype: String?
    ) {
        val filename = URLUtil.guessFileName(url, contentDisposition, mimetype)
        AlertDialog.Builder(this)
            .setTitle("Downloading")
            .setMessage("We are trying to download:  $filename")
            .setPositiveButton("Download") { _, _ ->
                val request = DownloadManager.Request(Uri.parse(url)).apply {
                    val cookie = CookieManager.getInstance().getCookie(url)
                    addRequestHeader("Cookie", cookie)
                    addRequestHeader("User-Agent", userAgent)
                    @Suppress("DEPRECATION")
                    allowScanningByMediaScanner()
                    setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, filename)
                }

                val downloadManager = getSystemService(DOWNLOAD_SERVICE) as DownloadManager
                downloadManager.enqueue(request)

                val onComplete = object : BroadcastReceiver() {
                    override fun onReceive(ctxt: Context?, intent: Intent?) {
                        Toast.makeText(applicationContext, "Download Complete", Toast.LENGTH_SHORT).show()
                    }
                }
                ContextCompat.registerReceiver(
                    this,
                    onComplete,
                    IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE),
                    ContextCompat.RECEIVER_EXPORTED
                )
            }
            .setNegativeButton("NOT NOW") { dialog, _ ->
                dialog.cancel()
                webView.goBack()
            }
            .show()
    }
}
