package com.dybala.recipesapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.dybala.recipesapp.databinding.ItemRecipeBinding

class RecipeAdapter(
    private val recipes: List<Recipe>,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemRecipeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recipe = recipes[position]
        holder.binding.tvRecipeName.text = recipe.name
        holder.binding.tvRecipeDescription.text = recipe.description
        Glide.with(holder.binding.ivRecipeImage.context)
            .load(recipe.imageUrl)
            .centerCrop()
            .into(holder.binding.ivRecipeImage)
        holder.binding.root.setOnClickListener { onClick(recipe.id) }
    }

    override fun getItemCount() = recipes.size
}