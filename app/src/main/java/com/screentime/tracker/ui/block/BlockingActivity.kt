package com.screentime.tracker.ui.blocking

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.screentime.tracker.R

class BlockingActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvMessage: TextView
    private lateinit var tvTimeUp: TextView

    private var countDownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_block_screen)

        // Get data from intent
        val category = intent.getStringExtra("category") ?: "Apps"
        val remainingMinutes = intent.getLongExtra("remaining_minutes", 0)

        setupUI(category, remainingMinutes)
        setupEdgeToEdge()
        startCountdown(remainingMinutes)
    }

    private fun setupUI(category: String, remainingMinutes: Long) {
        tvTitle = findViewById(R.id.tv_title)
        tvMessage = findViewById(R.id.tv_message)
        tvTimeUp = findViewById(R.id.tv_time_up)

        // Set message
        tvMessage.text = getString(R.string.block_message, category)

        // Initialize time display
        updateTimeDisplay(remainingMinutes)
    }

    private fun startCountdown(minutes: Long) {
        val millisInFuture = minutes * 60 * 1000 // Convert to milliseconds

        countDownTimer = object : CountDownTimer(millisInFuture, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val minutesRemaining = millisUntilFinished / 60000
                updateTimeDisplay(minutesRemaining)
            }

            override fun onFinish() {
                tvTimeUp.text = "00:00"
                // Auto close after limit resets (next day)
                finish()
            }
        }.start()
    }

    private fun updateTimeDisplay(minutes: Long) {
        val hours = minutes / 60
        val mins = minutes % 60
        tvTimeUp.text = String.format("%02d:%02d", hours, mins)
    }

    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onBackPressed() {
        // Disable back button - user cannot exit blocking screen
        // Do nothing
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}