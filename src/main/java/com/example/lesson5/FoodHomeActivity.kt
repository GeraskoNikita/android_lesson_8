package com.example.lesson5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lesson5.databinding.ActivityFoodMenuBinding

class FoodHomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        EdgeToEdge.enable(this)

        binding = ActivityFoodMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Обработчик системных inset-ов (status/navigation bar)
        val root = findViewById<android.view.View>(R.id.foodMenu)
                ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
                val systemBars: Insets = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Список категорий ---
        val categoriesList = arrayListOf(
                CategoryFood(R.drawable.ic_hamburger, "Burger"),
                CategoryFood(R.drawable.ic_pizza, "Pizza"),
                CategoryFood(R.drawable.ic_chicken, "Chicken")
        )

        val categoriesAdapter = CategoriesAdapter(categoriesList)
        val categoriesLayoutManager =
                LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        binding.categoryOne.apply {
            layoutManager = categoriesLayoutManager
            adapter = categoriesAdapter
        }

        // --- Список блюд (создан, если дальше нужен адаптер для блюд) ---
        val foodList = arrayListOf(
                Food(R.drawable.ic_hamburger, "Burger"),
                Food(R.drawable.ic_pizza, "Pizza"),
                Food(R.drawable.ic_chicken, "Chicken")
        )


    }
}
