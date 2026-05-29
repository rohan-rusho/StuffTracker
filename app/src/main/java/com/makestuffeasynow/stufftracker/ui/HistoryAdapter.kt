package com.makestuffeasynow.stufftracker.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.data.Item
import com.makestuffeasynow.stufftracker.databinding.ItemHistoryBinding
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter(private val onItemClick: (Item) -> Unit) :
    ListAdapter<Item, HistoryAdapter.HistoryViewHolder>(ItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class HistoryViewHolder(private val binding: ItemHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Item) {
            binding.tvHistoryName.text = item.name
            binding.tvHistoryLocation.text = "📍 ${item.location}"
            binding.tvHistoryTime.text = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(item.updatedAt))

            val isUpdated = item.updatedAt > item.createdAt + 1000 // Simple check
            if (isUpdated) {
                binding.chipAction.text = "Updated"
                binding.chipAction.setChipBackgroundColorResource(R.color.primary)
                binding.vActionDot.setBackgroundResource(R.drawable.circle_bg)
                binding.vActionDot.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#6C63FF"))
            } else {
                binding.chipAction.text = "Added"
                binding.chipAction.setChipBackgroundColorResource(R.color.success)
                binding.vActionDot.setBackgroundResource(R.drawable.circle_bg)
                binding.vActionDot.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#10B981"))
            }

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    class ItemDiffCallback : DiffUtil.ItemCallback<Item>() {
        override fun areItemsTheSame(oldItem: Item, newItem: Item): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Item, newItem: Item): Boolean = oldItem == newItem
    }
}
