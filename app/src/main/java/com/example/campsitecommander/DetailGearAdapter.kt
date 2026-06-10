package com.example.campsitecommander

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.campsitecommander.databinding.ItemGearBinding

class DetailGearAdapter(private val onItemClick: ((GearItem) -> Unit)? = null) : ListAdapter<GearItem, DetailGearAdapter.ViewHolder>(GearDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemGearBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), onItemClick)
    }

    class ViewHolder(private val binding: ItemGearBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: GearItem, onItemClick: ((GearItem) -> Unit)?) {
            binding.tvItemName.text = item.name
            binding.tvItemCategory.text = item.category
            binding.tvItemQuantity.text = binding.root.context.getString(R.string.quantity_format, item.quantity)
            binding.cbPacked.isChecked = item.isPacked
            
            binding.root.setOnClickListener {
                onItemClick?.invoke(item)
            }
        }
    }

    class GearDiffCallback : DiffUtil.ItemCallback<GearItem>() {
        override fun areItemsTheSame(oldItem: GearItem, newItem: GearItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: GearItem, newItem: GearItem): Boolean {
            return oldItem == newItem
        }
    }
}
