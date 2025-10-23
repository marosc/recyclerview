package eu.mcomputing.rv

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ComplexAdapter : RecyclerView.Adapter<ComplexViewHolder>() {
    val data = mutableListOf<String>()

    override fun getItemCount(): Int {
        return data.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComplexViewHolder {
        return ComplexViewHolder.from(parent)
    }

    override fun onBindViewHolder(holder: ComplexViewHolder, position: Int) {
        val item = data[position]
        holder.bind(item)
    }
}