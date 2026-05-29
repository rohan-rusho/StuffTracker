package com.makestuffeasynow.stufftracker.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.data.Item
import com.makestuffeasynow.stufftracker.databinding.ItemCardBinding

class ItemAdapter(
    private val onItemClick: (Item) -> Unit,
    private val onFavClick: (Item) -> Unit
) : ListAdapter<Item, ItemAdapter.ItemViewHolder>(ItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ItemViewHolder(private val binding: ItemCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Item) {
            binding.tvItemName.text = item.name
            binding.tvLocation.text = "📍 ${item.location}"
            binding.categoryChip.text = item.category
            
            if (item.isFavourite) {
                binding.ivFavourite.setImageResource(R.drawable.ic_favorite_filled)
            } else {
                binding.ivFavourite.setImageResource(R.drawable.ic_favorite)
            }

            // Set category icon and color based on category
            setCategoryStyle(item.category)

            binding.root.setOnClickListener { onItemClick(item) }
            binding.ivFavourite.setOnClickListener { onFavClick(item) }
        }

        private fun setCategoryStyle(category: String) {
            val (icon, color) = when (category) {
                "Electronics" -> R.drawable.ic_items to "#6C63FF"
                "Documents" -> R.drawable.ic_items to "#FF6584"
                "Clothing" -> R.drawable.ic_items to "#10B981"
                "Kitchen" -> R.drawable.ic_items to "#F59E0B"
                "Tools" -> R.drawable.ic_items to "#6B7280"
                "Medicine" -> R.drawable.ic_items to "#EF4444"
                else -> R.drawable.ic_items to "#6C63FF"
            }
            binding.ivCategoryIcon.setImageResource(icon)
            binding.categoryCircle.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor(color))
        }
    }

    class ItemDiffCallback : DiffUtil.ItemCallback<Item>() {
        override fun areItemsTheSame(oldItem: Item, newItem: Item): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Item, newItem: Item): Boolean = oldItem == newItem
    }
}
