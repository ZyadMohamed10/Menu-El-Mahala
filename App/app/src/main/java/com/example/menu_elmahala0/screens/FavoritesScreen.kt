package com.example.menu_elmahala0.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.menu_elmahala0.Restaurant
import com.example.menu_elmahala0.ui.theme.NavyText
import com.example.menu_elmahala0.ui.theme.SkyBluePrimary
import com.example.menu_elmahala0.ui.theme.WhiteBackground

@Composable
fun FavoritesScreen(
    restaurants: List<Restaurant>,
    favoriteIds: Set<Int>,
    onToggleFavorite: (Int) -> Unit,
    onRestaurantClick: (Int) -> Unit
) {
    val favoriteRestaurants = remember(restaurants, favoriteIds) {
        restaurants.filter { favoriteIds.contains(it.id) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteBackground)
    ) {
        Text(
            text = "المفضلة",
            style = MaterialTheme.typography.headlineLarge,
            color = NavyText,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)
        )

        if (favoriteRestaurants.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = SkyBluePrimary,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "قائمة المفضلة فارغة حالياً",
                        style = MaterialTheme.typography.titleMedium,
                        color = NavyText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "اضغط على أيقونة القلب في أي مطعم لحفظه هنا للوصول السريع",
                        style = MaterialTheme.typography.bodyMedium,
                        color = NavyText.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favoriteRestaurants, key = { it.id }) { restaurant ->
                    RestaurantCard(
                        restaurant = restaurant,
                        isFavorite = true,
                        onToggleFavorite = { onToggleFavorite(restaurant.id) },
                        onClick = { onRestaurantClick(restaurant.id) }
                    )
                }
            }
        }
    }
}