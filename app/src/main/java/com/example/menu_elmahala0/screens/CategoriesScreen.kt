package com.example.menu_elmahala0.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.menu_elmahala0.Restaurant
import com.example.menu_elmahala0.ui.theme.LightBlueSurface
import com.example.menu_elmahala0.ui.theme.NavyText
import com.example.menu_elmahala0.ui.theme.SkyBluePrimary
import com.example.menu_elmahala0.ui.theme.WhiteBackground

@Composable
fun CategoriesScreen(
    restaurants: List<Restaurant>,
    favoriteIds: Set<Int>,
    onToggleFavorite: (Int) -> Unit,
    onRestaurantClick: (Int) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("الكل") }
    var sortByRating by remember { mutableStateOf(false) }

    val categories = remember(restaurants) {
        listOf("الكل") + restaurants.map { it.category }.distinct()
    }

    val displayedRestaurants = remember(restaurants, selectedCategory, sortByRating) {
        val filtered = if (selectedCategory == "الكل") {
            restaurants
        } else {
            restaurants.filter { it.category == selectedCategory }
        }
        if (sortByRating) filtered.sortedByDescending { it.rating } else filtered
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteBackground)
    ) {
        // العنوان وزر الترتيب بالتقييم
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "التصنيفات",
                style = MaterialTheme.typography.headlineLarge,
                color = NavyText
            )

            FilterChip(
                selected = sortByRating,
                onClick = { sortByRating = !sortByRating },
                label = {
                    Text(
                        text = "الأعلى تقييماً",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = NavyText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Sort,
                        contentDescription = null,
                        tint = NavyText,
                        modifier = Modifier.size(18.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = SkyBluePrimary,
                    containerColor = LightBlueSurface
                ),
                border = null,
                shape = RoundedCornerShape(12.dp)
            )
        }

        // شريط التصنيفات الأفقي
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories, key = { it }) { category ->
                val isSelected = category == selectedCategory
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedCategory = category },
                    label = {
                        Text(
                            text = category,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = NavyText
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SkyBluePrimary,
                        containerColor = LightBlueSurface
                    ),
                    border = null,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

        // قائمة المطاعم بعد الفلترة والترتيب
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(displayedRestaurants, key = { it.id }) { restaurant ->
                RestaurantCard(
                    restaurant = restaurant,
                    isFavorite = favoriteIds.contains(restaurant.id),
                    onToggleFavorite = { onToggleFavorite(restaurant.id) },
                    onClick = { onRestaurantClick(restaurant.id) }
                )
            }
        }
    }
}