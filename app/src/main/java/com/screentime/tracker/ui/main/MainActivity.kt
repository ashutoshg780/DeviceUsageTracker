package com.screentime.tracker.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.nativead.NativeAdView
import com.google.android.material.button.MaterialButton
import com.screentime.tracker.R
import com.screentime.tracker.ScreenTimeApp
import com.screentime.tracker.adapter.CategoryAdapter
import com.screentime.tracker.ui.settings.SettingsActivity

class MainActivity : AppCompatActivity() {

    private val adsManager = ScreenTimeApp.adsManager
    private lateinit var viewModel: MainViewModel
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var rvCategories: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        setupUI()
        setupEdgeToEdge()
        setupObservers()
        loadAds()
    }

    private fun setupUI() {
        // Setup RecyclerView
        rvCategories = findViewById(R.id.rv_categories)
        progressBar = findViewById(R.id.progress_bar)

        rvCategories.layoutManager = LinearLayoutManager(this)
        categoryAdapter = CategoryAdapter(emptyList())
        rvCategories.adapter = categoryAdapter

        // Manage Limits button
        findViewById<MaterialButton>(R.id.btn_manage_limits).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun setupObservers() {
        viewModel.categoryUsageMap.observe(this) { usageMap ->
            val categoryList = usageMap.values.toList()
            categoryAdapter.updateData(categoryList)
        }

        viewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun loadAds() {
        // Load Banner Ad
        val bannerAd = findViewById<AdView>(R.id.ad_view_banner)
        adsManager.loadBannerAd(bannerAd)

        // Load Native Ad
        val nativeAdView = findViewById<NativeAdView>(R.id.ad_view_native)
        adsManager.loadNativeAd(nativeAdView) {
            // Ad loaded successfully
        }

        // Preload interstitial for next screen
        adsManager.loadInterstitialAd()
    }

    override fun onResume() {
        super.onResume()
        // Increment counter for interstitial
        adsManager.incrementCounter()
        // Refresh usage data
        viewModel.refreshUsageData()
    }
}
