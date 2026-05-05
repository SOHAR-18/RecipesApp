package com.dybala.recipesapp

object RecipeData {
    val recipes = listOf(
        Recipe(
            id = 0,
            name = "Spaghetti Bolognese",
            description = "A classic Italian pasta dish with rich meat sauce.",
            ingredients = listOf("400g spaghetti", "500g ground beef", "1 onion", "2 garlic cloves", "400g canned tomatoes", "2 tbsp olive oil", "Salt & pepper", "Parmesan cheese"),
            instructions = "1. Cook spaghetti as directed.\n2. Fry onion and garlic in oil.\n3. Add beef and cook until brown.\n4. Add tomatoes, season, simmer 20 mins.\n5. Serve over pasta with Parmesan.",
            imageUrl = "https://images.unsplash.com/photo-1551892374-ecf8754cf8b0?w=600"
        ),
        Recipe(
            id = 1,
            name = "Chicken Curry",
            description = "A warming fragrant curry with coconut milk.",
            ingredients = listOf("500g chicken breast", "1 can coconut milk", "2 tbsp curry powder", "1 onion", "3 garlic cloves", "2 tbsp oil", "Salt", "Rice to serve"),
            instructions = "1. Fry onion and garlic until golden.\n2. Add curry powder, stir 1 min.\n3. Add chicken, cook 5 mins.\n4. Pour coconut milk, simmer 20 mins.\n5. Serve with rice.",
            imageUrl = "https://images.unsplash.com/photo-1565557623262-b51c2513a641?w=600"
        ),
        Recipe(
            id = 2,
            name = "Avocado Toast",
            description = "Quick healthy breakfast in minutes.",
            ingredients = listOf("2 slices bread", "1 avocado", "Lemon juice", "Salt", "Chili flakes", "2 eggs (optional)"),
            instructions = "1. Toast the bread.\n2. Mash avocado with lemon, salt, chili.\n3. Spread on toast.\n4. Top with fried egg if desired.",
            imageUrl = "https://images.unsplash.com/photo-1588137378633-dea1336ce1e2?w=600"
        ),
        Recipe(
            id = 3,
            name = "Chocolate Brownies",
            description = "Fudgy rich brownies everyone loves.",
            ingredients = listOf("200g dark chocolate", "150g butter", "3 eggs", "200g sugar", "100g flour", "Pinch of salt"),
            instructions = "1. Preheat oven to 180C.\n2. Melt chocolate and butter.\n3. Whisk eggs and sugar.\n4. Combine all ingredients.\n5. Bake 25 mins.",
            imageUrl = "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=600"
        ),
        Recipe(
            id = 4,
            name = "Greek Salad",
            description = "Fresh Mediterranean salad.",
            ingredients = listOf("3 tomatoes", "1 cucumber", "1 red onion", "200g feta", "100g olives", "3 tbsp olive oil", "Oregano", "Salt"),
            instructions = "1. Chop tomatoes, cucumber, onion.\n2. Add olives and feta.\n3. Drizzle olive oil.\n4. Season with oregano and salt.\n5. Toss and serve.",
            imageUrl = "https://images.unsplash.com/photo-1540189549336-e6e99c3679fe?w=600"
        )
    )
}