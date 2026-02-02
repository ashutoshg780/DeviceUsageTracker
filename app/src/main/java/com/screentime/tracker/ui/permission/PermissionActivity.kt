package com.screentime.tracker.ui.permission

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.screentime.tracker.R
import com.screentime.tracker.ui.main.MainActivity
import com.screentime.tracker.utils.PermissionUtils

class PermissionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_permission)

        setupUI()
        setupEdgeToEdge()
    }

    private fun setupUI() {
        findViewById<MaterialButton>(R.id.btn_grant_permission).setOnClickListener {
            PermissionUtils.openUsageAccessSettings(this)
        }
    }

    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        // Check permission when returning from settings
        if (PermissionUtils.hasUsageStatsPermission(this)) {
            navigateToMain()
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}