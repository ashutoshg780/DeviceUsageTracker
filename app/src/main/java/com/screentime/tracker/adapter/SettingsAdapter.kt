package com.screentime.tracker.adapter

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.screentime.tracker.R
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.utils.Constants

class SettingsAdapter(
    private var policies: List<CategoryPolicyEntity>,
    private val onPolicyChanged: (CategoryPolicyEntity) -> Unit
) : RecyclerView.Adapter<SettingsAdapter.SettingsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SettingsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_setting, parent, false)
        return SettingsViewHolder(view)
    }

    override fun onBindViewHolder(holder: SettingsViewHolder, position: Int) {
        val policy = policies[position]
        holder.bind(policy)
    }

    override fun getItemCount(): Int = policies.size

    fun updateData(newList: List<CategoryPolicyEntity>) {
        policies = newList
        notifyDataSetChanged()
    }

    inner class SettingsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvCategoryName: TextView = itemView.findViewById(R.id.tv_category_name)
        private val etLimit: EditText = itemView.findViewById(R.id.et_limit)
        private val btnDecrease: Button = itemView.findViewById(R.id.btn_decrease)
        private val btnIncrease: Button = itemView.findViewById(R.id.btn_increase)
        private val switchEnabled: Switch = itemView.findViewById(R.id.switch_enabled)

        fun bind(policy: CategoryPolicyEntity) {
            tvCategoryName.text = policy.category
            etLimit.setText(policy.dailyLimitMinutes.toString())
            switchEnabled.isChecked = policy.isEnabled

            // Decrease button
            btnDecrease.setOnClickListener {
                val currentLimit = etLimit.text.toString().toIntOrNull() ?: 0
                val newLimit = (currentLimit - 5).coerceAtLeast(Constants.MIN_LIMIT_MINUTES)
                etLimit.setText(newLimit.toString())
                notifyPolicyChanged(policy.copy(dailyLimitMinutes = newLimit))
            }

            // Increase button
            btnIncrease.setOnClickListener {
                val currentLimit = etLimit.text.toString().toIntOrNull() ?: 0
                val newLimit = (currentLimit + 5).coerceAtMost(Constants.MAX_LIMIT_MINUTES)
                etLimit.setText(newLimit.toString())
                notifyPolicyChanged(policy.copy(dailyLimitMinutes = newLimit))
            }

            // Edit text change
            etLimit.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    val newLimit = s.toString().toIntOrNull() ?: return
                    if (newLimit in Constants.MIN_LIMIT_MINUTES..Constants.MAX_LIMIT_MINUTES) {
                        notifyPolicyChanged(policy.copy(dailyLimitMinutes = newLimit))
                    }
                }
            })

            // Switch toggle
            switchEnabled.setOnCheckedChangeListener { _, isChecked ->
                notifyPolicyChanged(policy.copy(isEnabled = isChecked))
            }
        }

        private fun notifyPolicyChanged(updatedPolicy: CategoryPolicyEntity) {
            onPolicyChanged(updatedPolicy)
        }
    }
}
