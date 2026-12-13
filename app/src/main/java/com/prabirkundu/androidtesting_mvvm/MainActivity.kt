package com.prabirkundu.androidtesting_mvvm

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.prabirkundu.androidtesting_mvvm.adapter.ProductAdapter
import com.prabirkundu.androidtesting_mvvm.utils.NetworkResult
import com.prabirkundu.androidtesting_mvvm.viewmodels.MainViewModels
import com.prabirkundu.androidtesting_mvvm.viewmodels.MainViewModelsFactory

class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivity"
    lateinit var mainViewModels: MainViewModels
    lateinit var recyclerView: RecyclerView
    lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val repository = (application as StoreApplication).productRepository
        mainViewModels = ViewModelProvider(this, MainViewModelsFactory(repository))
            .get(MainViewModels::class.java)
        mainViewModels.getProducts()
        mainViewModels.products.observe(this, Observer {
            when(it){
                is NetworkResult.Success -> {
                    Log.d(TAG, "onCreate: "+it.data.toString())
                    adapter = ProductAdapter(it.data!!)
                    recyclerView.adapter = adapter
                }
                is NetworkResult.Error -> {

                }

                is NetworkResult.Loading -> {

                }
            }
        })
    }
}