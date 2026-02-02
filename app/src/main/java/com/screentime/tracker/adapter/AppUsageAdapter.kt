package com.screentime.tracker.adapter

import android.content.pm.PackageManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.screentime.tracker.R
import com.screentime.tracker.data.entity.AppUsageEntity

class AppUsageAdapter(
    private var appList: List<AppUsageEntity>
) : RecyclerView.Adapter<AppUsageAdapter.AppUsageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppUsageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_usage, parent, false)
        return AppUsageViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppUsageViewHolder, position: Int) {
        val app = appList[position]
        holder.bind(app)
    }

    override fun getItemCount(): Int = appList.size

    fun updateData(newList: List<AppUsageEntity>) {
        appList = newList
        notifyDataSetChanged()
    }

    inner class AppUsageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivAppIcon: ImageView = itemView.findViewById(R.id.iv_app_icon)
        private val tvAppName: TextView = itemView.findViewById(R.id.tv_app_name)
        private val tvPackageName: TextView = itemView.findViewById(R.id.tv_package_name)
        private val tvUsageTime: TextView = itemView.findViewById(R.id.tv_usage_time)
        private val progressUsage: ProgressBar = itemView.findViewById(R.id.progress_usage)

        fun bind(app: AppUsageEntity) {
            tvAppName.text = app.appName
            tvPackageName.text = app.packageName
            tvUsageTime.text = "${app.usageTimeMinutes} min"

            // Load app icon
            try {
                val packageManager = itemView.context.packageManager
                val appIcon = packageManager.getApplicationIcon(app.packageName)
                ivAppIcon.setImageDrawable(appIcon)
            } catch (e: PackageManager.NameNotFoundException) {
                ivAppIcon.setImageResource(R.drawable.ic_apps)
            }

            // Calculate progress (relative to highest usage in list)
            val maxUsage = appList.maxOfOrNull { it.usageTimeMinutes } ?: 1L
            val progress = if (maxUsage > 0) {
                ((app.usageTimeMinutes.toFloat() / maxUsage.toFloat()) * 100).toInt()
            } else {
                0
            }
            progressUsage.progress = progress
        }
    }
}
