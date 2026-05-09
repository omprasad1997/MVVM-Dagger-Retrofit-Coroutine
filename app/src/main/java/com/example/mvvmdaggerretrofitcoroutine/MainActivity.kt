package com.example.mvvmdaggerretrofitcoroutine

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.mvvmdaggerretrofitcoroutine.viewmodels.MainViewModel
import com.example.mvvmdaggerretrofitcoroutine.viewmodels.MainViewModelFactory
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    lateinit var mainViewModel: MainViewModel

    @Inject
    lateinit var mainViewModelFactory: MainViewModelFactory

    private val products: TextView
        get() = findViewById(R.id.products)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        (application as FakerApplication).applicationComponent.inject(this)

        val map = (application as FakerApplication).applicationComponent.getMap()

        mainViewModel = ViewModelProvider(this, mainViewModelFactory).get(MainViewModel::class.java)
        mainViewModel.productsLiveData.observe(this) {
            products.text = it.joinToString { x -> x.title + "\n\n" }
        }
    }
}