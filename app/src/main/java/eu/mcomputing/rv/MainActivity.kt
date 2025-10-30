package eu.mcomputing.rv

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val viewModel = ViewModelProvider(this).get(MarsViewModel::class.java)


        findViewById<RecyclerView>(R.id.my_list).layoutManager =
            LinearLayoutManager(
            this,
            RecyclerView.VERTICAL,
            false
        )

//        findViewById<RecyclerView>(R.id.my_list).layoutManager =
//            GridLayoutManager(
//            this,
//            3,
//            RecyclerView.HORIZONTAL,
//            true)

//        val adapter = JustTextAdapter()
        val adapter = ComplexAdapter()

        findViewById<RecyclerView>(R.id.my_list).adapter = adapter

//        adapter.data.add("Prve")
//        adapter.notifyDataSetChanged()

//        for (i in 1..100){
//            adapter.data.add("Slovo "+i.toString())
//        }

//        adapter.notifyDataSetChanged()

        viewModel.items.observe(this){
            it?.let {
                it.forEach {
                    Log.d("z_internetu","je mars "+it.toString())
                }
//                adapter.updateItems(it.map { MarsItem(it.id,it.img_src,it.price, it.type) })
            }
        }

        viewModel.loadMars(this)

        findViewById<TextView>(R.id.hello).setOnClickListener { viewModel.loadMars(it.context) }

        viewModel.getDbItems(this).observe(this){
            it?.let {
                it.forEach {
                    Log.d("z_db","je mars "+it.toString())
                }
                adapter.updateItems(it)
            }

        }
    }
}