package eu.mcomputing.rv

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView

class ComplexAdapter : RecyclerView.Adapter<ComplexViewHolder>() {
    private var items: List<MarsItem> = mutableListOf()

    fun getItems() = items

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComplexViewHolder {
        return ComplexViewHolder.from(parent)
    }

    override fun onBindViewHolder(holder: ComplexViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item)
    }

    fun updateItems(newItems: List<MarsItem>) {
        val diffCallback = ItemDiffCallback(items, newItems)
        val diffResult = DiffUtil.calculateDiff(diffCallback)

        items = newItems
        diffResult.dispatchUpdatesTo(this)
    }
}