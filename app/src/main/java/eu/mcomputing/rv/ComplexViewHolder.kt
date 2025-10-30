package eu.mcomputing.rv

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class ComplexViewHolder private constructor(itemView: View) :
    RecyclerView.ViewHolder(itemView){
    fun bind(item: MarsItem){
        (itemView.findViewById(R.id.my_text) as TextView).text =
            "Pozemok "+item.id+" cena: "+item.price
        (itemView.findViewById(R.id.my_button) as MaterialButton).text =
            if (item.type.compareTo("buy")==0) "Buy" else "Rent"

    }

    companion object {
        fun from(parent: ViewGroup): ComplexViewHolder {
            val layoutInflater = LayoutInflater.from(parent.context)
            val view = layoutInflater.inflate(R.layout.complex_row,
                parent, false)

            return ComplexViewHolder(view)
        }
    }
}