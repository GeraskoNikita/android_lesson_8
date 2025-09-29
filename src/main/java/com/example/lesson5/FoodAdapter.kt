package com.example.lesson5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lesson5.databinding.ItemFoodBinding

class FoodAdapter(
        private var categoryFoodArrayList: ArrayList<CategoryFood>
) : RecyclerView.Adapter<FoodAdapter.FoodHolder>() {

override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodHolder {
    val binding = ItemFoodBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
    )
    return FoodHolder(binding)
}

override fun onBindViewHolder(holder: FoodHolder, position: Int) {
    holder.bind(categoryFoodArrayList[position])
}

override fun getItemCount(): Int = categoryFoodArrayList.size

fun getCategoryFoodArrayList(): ArrayList<CategoryFood> = categoryFoodArrayList

fun setCategoryFoodArrayList(newList: ArrayList<CategoryFood>) {
    categoryFoodArrayList = newList
    notifyDataSetChanged() // обновим список после изменения
}

class FoodHolder(
        private val binding: ItemFoodBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(category: CategoryFood) {
        binding.textCategory.text = category.title
        binding.icon.setImageResource(category.iconRes)
    }
}
}
