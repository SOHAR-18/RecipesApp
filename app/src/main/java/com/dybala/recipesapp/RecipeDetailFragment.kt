package com.dybala.recipesapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.dybala.recipesapp.databinding.FragmentRecipeDetailBinding

class RecipeDetailFragment : Fragment() {

    private var _binding: FragmentRecipeDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRecipeDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recipeId = arguments?.getInt("recipeId") ?: 0
        val recipe = RecipeData.recipes[recipeId]

        binding.tvDetailName.text = recipe.name
        binding.tvDetailIngredients.text = recipe.ingredients.joinToString("\n• ", "• ")
        binding.tvDetailInstructions.text = recipe.instructions

        Glide.with(this)
            .load(recipe.imageUrl)
            .centerCrop()
            .into(binding.ivDetailImage)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}