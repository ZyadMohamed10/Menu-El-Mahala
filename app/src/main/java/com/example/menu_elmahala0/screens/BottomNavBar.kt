package com.example.menu_elmahala0.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.menu_elmahala0.ui.theme.LightBlueSurface
import com.example.menu_elmahala0.ui.theme.NavyText
import com.example.menu_elmahala0.ui.theme.SkyBluePrimary

@Composable
fun BottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    NavigationBar(
        containerColor = Color.White //
    ) {
        // 1. زرار الرئيسية
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { onNavigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "الرئيسية") },
            label = { Text("الرئيسية") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = NavyText,
                selectedTextColor = NavyText,
                indicatorColor = LightBlueSurface
            )
        )

        // 2. زرار التصنيفات
        NavigationBarItem(
            selected = currentRoute == "categories",
            onClick = { onNavigate("categories") },
            icon = { Icon(Icons.Default.Menu, contentDescription = "التصنيفات") },
            label = { Text("التصنيفات") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = NavyText,
                selectedTextColor = NavyText,
                indicatorColor = LightBlueSurface
            )
        )

        // 3. زرار المفضلة
        NavigationBarItem(
            selected = currentRoute == "favorites",
            onClick = { onNavigate("favorites") },
            icon = { Icon(Icons.Default.Favorite, contentDescription = "المفضلة") },
            label = { Text("المفضلة") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = NavyText,
                selectedTextColor = NavyText,
                indicatorColor = LightBlueSurface
            )
        )
    }
}