package eu.mcomputing.rv

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TextViewHolder private constructor(itemView: View) : RecyclerView.ViewHolder(itemView){
    fun bind(item: String){
        (itemView as TextView).text = item
    }

    companion object {
        fun from(parent: ViewGroup): TextViewHolder {
            val layoutInflater = LayoutInflater.from(parent.context)
            val view = layoutInflater.inflate(R.layout.just_text, parent, false)

            return TextViewHolder(view)
        }
    }
}