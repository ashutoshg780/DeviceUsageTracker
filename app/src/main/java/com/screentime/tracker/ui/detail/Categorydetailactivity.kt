package com.screentime.tracker.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.screentime.tracker.R
import com.screentime.tracker.adapter.AppUsageAdapter
import com.screentime.tracker.utils.Constants

class CategoryDetailActivity : AppCompatActivity() {

    private lateinit var viewModel: CategoryDetailViewModel
    private lateinit var toolbar: MaterialToolbar
    private lateinit var rvApps: RecyclerView
    private lateinit var tvTotalUsage: TextView
    private lateinit var tvLimitInfo: TextView
    private lateinit var tvRemainingTime: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var layoutEmptyState: LinearLayout
    private lateinit var appAdapter: AppUsageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category_detail)

        viewModel = ViewModelProvider(this)[CategoryDetailViewModel::class.java]

        // Get category from intent
        val category = intent.getStringExtra(Constants.EXTRA_CATEGORY) ?: "Unknown"

        setupUI(category)
        setupEdgeToEdge()
        setupObservers()

        // Load data
        viewModel.loadCategoryData(category)
    }

    private fun setupUI(category: String) {
        // Setup toolbar
        toolbar = findViewById(R.id.toolbar)
        toolbar.title = category
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        // Initialize views
        rvApps = findViewById(R.id.rv_apps)
        tvTotalUsage = findViewById(R.id.tv_total_usage)
        tvLimitInfo = findViewById(R.id.tv_limit_info)
        tvRemainingTime = findViewById(R.id.tv_remaining_time)
        progressBar = findViewById(R.id.progress_bar)
        layoutEmptyState = findViewById(R.id.layout_empty_state)

        // Setup RecyclerView
        rvApps.layoutManager = LinearLayoutManager(this)
        appAdapter = AppUsageAdapter(emptyList())
        rvApps.adapter = appAdapter
    }

    private fun setupObservers() {
        viewModel.appsForCategory.observe(this) { apps ->
            if (apps.isEmpty()) {
                rvApps.visibility = View.GONE
                layoutEmptyState.visibility = View.VISIBLE
            } else {
                rvApps.visibility = View.VISIBLE
                layoutEmptyState.visibility = View.GONE
                appAdapter.updateData(apps)
            }
        }

        viewModel.categoryInfo.observe(this) { info ->
            tvTotalUsage.text = "Total Usage: ${info.totalUsage} min"
            tvLimitInfo.text = "Daily Limit: ${info.dailyLimit} min"
            tvRemainingTime.text = "Remaining: ${info.remainingTime} min"

            // Change color based on remaining time
            when {
                info.remainingTime <= 0 -> {
                    tvRemainingTime.setTextColor(getColor(android.R.color.holo_red_dark))
                }
                info.remainingTime <= 10 -> {
                    tvRemainingTime.setTextColor(getColor(android.R.color.holo_orange_dark))
                }
                else -> {
                    tvRemainingTime.setTextColor(getColor(android.R.color.holo_green_dark))
                }
            }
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
}
