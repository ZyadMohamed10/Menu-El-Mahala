package com.example.menu_elmahala0.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.menu_elmahala0.Restaurant
import com.example.menu_elmahala0.ui.theme.LightBlueSurface
import com.example.menu_elmahala0.ui.theme.NavyText
import com.example.menu_elmahala0.ui.theme.SkyBluePrimary
import com.example.menu_elmahala0.ui.theme.WhiteBackground
@Composable
fun HomeScreen(
    restaurants: List<Restaurant>,
    favoriteIds: Set<Int>,
    onToggleFavorite: (Int) -> Unit,
    onRestaurantClick: (Int) -> Unit,
    onNavigateToCategories: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredRestaurants = remember(restaurants, searchQuery) {
        if (searchQuery.isBlank()) {
            restaurants
        } else {
            restaurants.filter {
                it.name.contains(searchQuery.trim(), ignoreCase = true) ||
                        it.category.contains(searchQuery.trim(), ignoreCase = true) ||
                        it.address.contains(searchQuery.trim(), ignoreCase = true)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteBackground)
    ) {
        // رأس الشاشة الرئيسية مع ضبط المساحات والترتيب في RTL
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 12.dp)
            ) {
                Text(
                    text = "منيو المحلة",
                    style = MaterialTheme.typography.headlineLarge,
                    color = NavyText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "اكتشف أفضل المطاعم والمنيوهات في المحلة الكبرى",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NavyText.copy(alpha = 0.75f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            FilledTonalButton(
                onClick = onNavigateToCategories,
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = LightBlueSurface,
                    contentColor = NavyText
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Category,
                    contentDescription = "التصنيفات",
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "التصنيفات",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        // خانة البحث
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    text = "ابحث عن مطعم...",
                    color = NavyText.copy(alpha = 0.5f),
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "بحث",
                    tint = NavyText
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "مسح البحث",
                            tint = NavyText
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SkyBluePrimary,
                unfocusedBorderColor = LightBlueSurface,
                focusedContainerColor = LightBlueSurface.copy(alpha = 0.45f),
                unfocusedContainerColor = LightBlueSurface.copy(alpha = 0.45f),
                focusedTextColor = NavyText,
                unfocusedTextColor = NavyText
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        // عنوان القائمة
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "المطاعم المتاحة",
                style = MaterialTheme.typography.titleLarge,
                color = NavyText
            )
            Text(
                text = "${filteredRestaurants.size} مطعم",
                style = MaterialTheme.typography.bodyMedium,
                color = NavyText.copy(alpha = 0.7f)
            )
        }

        // قائمة المطاعم
        if (filteredRestaurants.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "لا توجد نتائج مطابقة لبحثك",
                    style = MaterialTheme.typography.titleMedium,
                    color = NavyText.copy(alpha = 0.7f)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredRestaurants, key = { it.id }) { restaurant ->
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
}