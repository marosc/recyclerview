package eu.mcomputing.rv

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class JustTextAdapter : RecyclerView.Adapter<TextViewHolder>() {
    val data = mutableListOf<String>()

    override fun getItemCount(): Int {
        return data.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TextViewHolder {
        return TextViewHolder.from(parent)
    }

    override fun onBindViewHolder(holder: TextViewHolder, position: Int) {
        val item = data[position]
        holder.bind(item)
    }
}