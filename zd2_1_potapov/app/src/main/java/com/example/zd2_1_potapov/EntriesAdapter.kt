package com.example.zd2_1_potapov

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView


class EntriesAdapter(
    private val onDeleteClick: (StepEntry) -> Unit
) : ListAdapter<StepEntry, EntriesAdapter.ViewHolder>(DiffCallback()) {

    class DiffCallback : DiffUtil.ItemCallback<StepEntry>() {
        override fun areItemsTheSame(oldItem: StepEntry, newItem: StepEntry) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: StepEntry, newItem: StepEntry) =
            oldItem == newItem
    }

    inner class ViewHolder(val binding: ItemEntryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemEntryBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = getItem(position)
        holder.binding.apply {
            tvDate.text = entry.date
            tvSteps.text = "${entry.steps} шагов"
            btnDelete.setOnClickListener { onDeleteClick(entry) }
        }
    }
}