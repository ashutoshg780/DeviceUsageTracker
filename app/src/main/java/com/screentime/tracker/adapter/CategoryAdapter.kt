package com.screentime.tracker.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.screentime.tracker.R
import com.screentime.tracker.ui.detail.CategoryDetailActivity
import com.screentime.tracker.ui.main.CategoryUsageInfo
import com.screentime.tracker.utils.Constants

class CategoryAdapter(
    private var categoryList: List<CategoryUsageInfo>
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val categoryInfo = categoryList[position]
        holder.bind(categoryInfo)
    }

    override fun getItemCount(): Int = categoryList.size

    fun updateData(newList: List<CategoryUsageInfo>) {
        categoryList = newList
        notifyDataSetChanged()
    }

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cardView: CardView = itemView.findViewById(R.id.card_category)
        private val ivIcon: ImageView = itemView.findViewById(R.id.iv_category_icon)
        private val tvName: TextView = itemView.findViewById(R.id.tv_category_name)
        private val tvUsed: TextView = itemView.findViewById(R.id.tv_used_time)
        private val tvRemaining: TextView = itemView.findViewById(R.id.tv_remaining_time)
        private val tvStatus: TextView = itemView.findViewById(R.id.tv_status)
        private val progressBar: ProgressBar = itemView.findViewById(R.id.progress_usage)

        fun bind(categoryInfo: CategoryUsageInfo) {
            // Set category name
            tvName.text = categoryInfo.category

            // Set icon based on category
            ivIcon.setImageResource(getCategoryIcon(categoryInfo.category))

            // Set usage info
            tvUsed.text = "Used: ${categoryInfo.usedMinutes} min"
            tvRemaining.text = "Remaining: ${categoryInfo.remainingMinutes} min"

            // Set status badge
            if (categoryInfo.isLimitExceeded) {
                tvStatus.text = "Limit Reached"
                tvStatus.setBackgroundResource(R.drawable.bg_status_exceeded)
                tvStatus.visibility = View.VISIBLE
            } else if (categoryInfo.usedMinutes > 0) {
                tvStatus.text = "Active"
                tvStatus.setBackgroundResource(R.drawable.bg_status_active)
                tvStatus.visibility = View.VISIBLE
            } else {
                tvStatus.visibility = View.GONE
            }

            // Set progress bar
            val progress = if (categoryInfo.limitMinutes > 0) {
                ((categoryInfo.usedMinutes.toFloat() / categoryInfo.limitMinutes.toFloat()) * 100).toInt()
            } else {
                0
            }
            progressBar.progress = progress.coerceIn(0, 100)

            // Set progress bar color based on usage
            when {
                progress >= 100 -> progressBar.progressDrawable.setTint(
                    itemView.context.getColor(android.R.color.holo_red_dark)
                )
                progress >= 80 -> progressBar.progressDrawable.setTint(
                    itemView.context.getColor(android.R.color.holo_orange_dark)
                )
                else -> progressBar.progressDrawable.setTint(
                    itemView.context.getColor(android.R.color.holo_green_dark)
                )
            }

            // Click listener to open detail screen
            cardView.setOnClickListener {
                val context = itemView.context
                val intent = Intent(context, CategoryDetailActivity::class.java).apply {
                    putExtra(Constants.EXTRA_CATEGORY, categoryInfo.category)
                }
                context.startActivity(intent)
            }
        }

        private fun getCategoryIcon(category: String): Int {
            return when (category) {
                Constants.CATEGORY_SOCIAL_MEDIA -> R.drawable.ic_social_media
                Constants.CATEGORY_ENTERTAINMENT -> R.drawable.ic_entertainment
                Constants.CATEGORY_EDUCATION -> R.drawable.ic_education
                else -> R.drawable.ic_apps
            }
        }
    }
}
