package com.therishideveloper.smartbera

import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.navigation.NavigationView

open class BaseActivity : AppCompatActivity() {

    protected open val useLightStatusBar: Boolean = false

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(SettingsPrefs.wrapContext(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupEdgeToEdge()
    }

    override fun setContentView(layoutResID: Int) {
        super.setContentView(layoutResID)
        applySystemBarInsets()
    }

    override fun setContentView(view: View?) {
        super.setContentView(view)
        applySystemBarInsets()
    }

    protected fun isNightModeActive(): Boolean {
        val nightModeFlags = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return nightModeFlags == Configuration.UI_MODE_NIGHT_YES
    }

    protected fun getAppVersionName(): String {
        return runCatching {
            val packageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.getPackageInfo(
                    packageName,
                    PackageManager.PackageInfoFlags.of(0)
                )
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(packageName, 0)
            }
            packageInfo.versionName ?: "1.0.5"
        }.getOrDefault("1.0.5")
    }

    private fun setupEdgeToEdge() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        @Suppress("DEPRECATION")
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            window.statusBarColor = Color.TRANSPARENT
            window.navigationBarColor = Color.TRANSPARENT
        }
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.isAppearanceLightStatusBars = useLightStatusBar
        controller.isAppearanceLightNavigationBars = !isNightModeActive()
    }

    private fun applySystemBarInsets() {
        val contentView = findViewById<ViewGroup>(android.R.id.content) ?: return
        val rootView = contentView.getChildAt(0) ?: return

        val topBar = findTopBar(rootView)
        val scrollView = findFirstViewOfType<ScrollView>(rootView)
        val layRoot = rootView.findViewById<View>(R.id.layRoot)
        val navigationView = findFirstViewOfType<NavigationView>(rootView)
        val drawerFooter = rootView.findViewById<View>(R.id.drawerFooter)

        val topBarOrigPad = topBar?.let {
            intArrayOf(it.paddingLeft, it.paddingTop, it.paddingRight, it.paddingBottom)
        }
        val scrollOrigPad = scrollView?.let {
            intArrayOf(it.paddingLeft, it.paddingTop, it.paddingRight, it.paddingBottom)
        }
        val layRootOrigPad = layRoot?.let {
            intArrayOf(it.paddingLeft, it.paddingTop, it.paddingRight, it.paddingBottom)
        }
        val drawerFooterOrigPad = drawerFooter?.let {
            intArrayOf(it.paddingLeft, it.paddingTop, it.paddingRight, it.paddingBottom)
        }
        val rootOrigPad = intArrayOf(
            rootView.paddingLeft,
            rootView.paddingTop,
            rootView.paddingRight,
            rootView.paddingBottom
        )

        val navHeader = navigationView?.let { nav ->
            if (nav.headerCount > 0) nav.getHeaderView(0).findViewById<View>(R.id.drawarHeader) else null
        }
        val navHeaderOrigPad = navHeader?.let {
            intArrayOf(it.paddingLeft, it.paddingTop, it.paddingRight, it.paddingBottom)
        }

        if (topBar is Toolbar) {
            topBar.minimumHeight = dpToPx(56)
            topBar.layoutParams = topBar.layoutParams?.apply {
                height = ViewGroup.LayoutParams.WRAP_CONTENT
            }
            for (i in 0 until topBar.childCount) {
                val child = topBar.getChildAt(i)
                if (child is TextView) {
                    child.setPadding(
                        child.paddingLeft,
                        child.paddingTop,
                        maxOf(child.paddingRight, dpToPx(12)),
                        child.paddingBottom
                    )
                } else if (child is ImageView) {
                    val minSize = dpToPx(44)
                    if (child.layoutParams.width < minSize) {
                        val lp = child.layoutParams
                        lp.width = minSize
                        lp.height = minSize
                        child.layoutParams = lp
                        val iconPad = dpToPx(7)
                        child.setPadding(iconPad, iconPad, iconPad, iconPad)
                    }
                }
            }
        } else if (topBar != null) {
            topBar.minimumHeight = dpToPx(56)
            topBar.layoutParams = topBar.layoutParams?.apply {
                height = ViewGroup.LayoutParams.WRAP_CONTENT
            }
        }

        scrollView?.clipToPadding = false

        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )

            if (topBar != null && topBarOrigPad != null) {
                val extraBottom = if (topBar is Toolbar) dpToPx(8) else 0
                topBar.setPadding(
                    topBarOrigPad[0] + insets.left,
                    topBarOrigPad[1] + insets.top + dpToPx(4),
                    topBarOrigPad[2] + insets.right,
                    maxOf(topBarOrigPad[3], extraBottom)
                )
            } else {
                view.setPadding(
                    rootOrigPad[0] + insets.left,
                    rootOrigPad[1] + insets.top,
                    rootOrigPad[2] + insets.right,
                    rootOrigPad[3] + insets.bottom
                )
            }

            if (scrollView != null && scrollOrigPad != null) {
                scrollView.setPadding(
                    scrollOrigPad[0] + insets.left,
                    scrollOrigPad[1],
                    scrollOrigPad[2] + insets.right,
                    scrollOrigPad[3] + insets.bottom + dpToPx(16)
                )
            } else if (layRoot != null && layRootOrigPad != null) {
                layRoot.setPadding(
                    layRootOrigPad[0] + insets.left,
                    layRootOrigPad[1],
                    layRootOrigPad[2] + insets.right,
                    layRootOrigPad[3] + insets.bottom
                )
            }

            if (navHeader != null && navHeaderOrigPad != null) {
                navHeader.minimumHeight = dpToPx(150) + insets.top
                navHeader.layoutParams = navHeader.layoutParams?.apply {
                    height = ViewGroup.LayoutParams.WRAP_CONTENT
                }
                navHeader.setPadding(
                    navHeaderOrigPad[0],
                    navHeaderOrigPad[1] + insets.top + dpToPx(8),
                    navHeaderOrigPad[2],
                    navHeaderOrigPad[3] + dpToPx(8)
                )
            }

            if (drawerFooter != null && drawerFooterOrigPad != null) {
                drawerFooter.setPadding(
                    drawerFooterOrigPad[0],
                    drawerFooterOrigPad[1],
                    drawerFooterOrigPad[2],
                    drawerFooterOrigPad[3] + insets.bottom
                )
            } else if (navigationView != null) {
                navigationView.setPadding(
                    navigationView.paddingLeft,
                    navigationView.paddingTop,
                    navigationView.paddingRight,
                    insets.bottom
                )
            }

            windowInsets
        }
        ViewCompat.requestApplyInsets(rootView)
    }

    private fun findTopBar(root: View): View? {
        root.findViewById<View>(R.id.appBar)?.let { return it }
        root.findViewById<View>(R.id.layMyProfile)?.let { return it }
        return findFirstViewOfType<Toolbar>(root)
    }

    private inline fun <reified T : View> findFirstViewOfType(root: View): T? {
        val queue = ArrayDeque<View>()
        queue.add(root)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            if (current is T) return current
            if (current is ViewGroup) {
                for (i in 0 until current.childCount) {
                    queue.add(current.getChildAt(i))
                }
            }
        }
        return null
    }

    protected fun dpToPx(dp: Int): Int =
        (dp * resources.displayMetrics.density).toInt()
}
