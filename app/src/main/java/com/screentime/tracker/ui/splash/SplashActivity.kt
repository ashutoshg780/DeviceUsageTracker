package com.screentime.tracker.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.screentime.tracker.R
import com.screentime.tracker.ScreenTimeApp
import com.screentime.tracker.ui.main.MainActivity
import com.screentime.tracker.ui.permission.PermissionActivity
import com.screentime.tracker.utils.PermissionUtils

class SplashActivity : AppCompatActivity() {

    private val adsManager = ScreenTimeApp.adsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        setupEdgeToEdge()

        // Load ads
        adsManager.loadInterstitialAd()
        adsManager.loadAppOpenAd()

        // Show splash ad after delay
        Handler(Looper.getMainLooper()).postDelayed({
            showSplashAd()
        }, 2000)
    }

    private fun showSplashAd() {
        adsManager.showSplashAd(this) {
            navigateToNext()
        }
    }

    private fun navigateToNext() {
        val intent = if (PermissionUtils.hasUsageStatsPermission(this)) {
            Intent(this, MainActivity::class.java)
        } else {
            Intent(this, PermissionActivity::class.java)
        }
        startActivity(intent)
        finish()
    }

    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}