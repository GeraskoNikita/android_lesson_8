package com.example.lesson5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lesson5.databinding.ItemCategoriFoodBinding

class CategoriesAdapter(
        private val foodArrayList: ArrayList<CategoryFood>
) : RecyclerView.Adapter<CategoriesAdapter.CategoriesHolder>() {

override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoriesHolder {
    val binding = ItemCategoriFoodBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
    )
    return CategoriesHolder(binding)
}

override fun onBindViewHolder(holder: CategoriesHolder, position: Int) {
    holder.bind(foodArrayList[position])
}

override fun getItemCount(): Int = foodArrayList.size

class CategoriesHolder(
        val binding: ItemCategoriFoodBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(category: CategoryFood) {
        binding.textCategory.text = category.title
        binding.icon.setImageResource(category.iconRes)
    }
}
}
