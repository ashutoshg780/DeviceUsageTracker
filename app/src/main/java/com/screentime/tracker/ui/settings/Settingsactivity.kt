package com.screentime.tracker.ui.settings

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.screentime.tracker.R
import com.screentime.tracker.adapter.SettingsAdapter
import com.screentime.tracker.data.entity.CategoryPolicyEntity

class SettingsActivity : AppCompatActivity() {

    private lateinit var viewModel: SettingsViewModel
    private lateinit var toolbar: MaterialToolbar
    private lateinit var rvSettings: RecyclerView
    private lateinit var btnSave: MaterialButton
    private lateinit var settingsAdapter: SettingsAdapter
    private val updatedPolicies = mutableListOf<CategoryPolicyEntity>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        viewModel = ViewModelProvider(this)[SettingsViewModel::class.java]

        setupUI()
        setupEdgeToEdge()
        setupObservers()
    }

    private fun setupUI() {
        // Setup toolbar
        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        // Setup RecyclerView
        rvSettings = findViewById(R.id.rv_settings)
        rvSettings.layoutManager = LinearLayoutManager(this)

        settingsAdapter = SettingsAdapter(emptyList()) { updatedPolicy ->
            // Update policy in list
            val index = updatedPolicies.indexOfFirst { it.category == updatedPolicy.category }
            if (index != -1) {
                updatedPolicies[index] = updatedPolicy
            } else {
                updatedPolicies.add(updatedPolicy)
            }
        }
        rvSettings.adapter = settingsAdapter

        // Save button
        btnSave = findViewById(R.id.btn_save)
        btnSave.setOnClickListener {
            saveSettings()
        }
    }

    private fun setupObservers() {
        viewModel.allPolicies.observe(this) { policies ->
            settingsAdapter.updateData(policies)
            updatedPolicies.clear()
            updatedPolicies.addAll(policies)
        }

        viewModel.saveSuccess.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Settings saved successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun saveSettings() {
        viewModel.saveAllPolicies(updatedPolicies)
    }

    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
