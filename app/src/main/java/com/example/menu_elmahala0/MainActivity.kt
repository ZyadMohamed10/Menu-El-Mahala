package com.example.menu_elmahala0

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.menu_elmahala0.screens.*
import com.example.menu_elmahala0.ui.theme.Menu_ElMahala0Theme
import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            Menu_ElMahala0Theme {
                val context = LocalContext.current
                val restaurants = remember { loadRestaurantsFromAssets(context) }

                // استرجاع المفضلة المحفوظة وحفظ أي تغيير تلقائياً
                var favoriteIds by remember { mutableStateOf(loadFavoriteIds(context)) }
                val toggleFavorite: (Int) -> Unit = { id ->
                    val updated = if (favoriteIds.contains(id)) favoriteIds - id else favoriteIds + id
                    favoriteIds = updated
                    saveFavoriteIds(context, updated)
                }

                // إعداد متحكم التنقل ومعرفة الشاشة الحالية
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                // الشريط السفلي يظهر فقط في الشاشات الثلاث الرئيسية
                val showBottomBar = currentRoute in listOf("home", "categories", "favorites")

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            BottomNavBar(
                                currentRoute = currentRoute,
                                onNavigate = { route ->
                                    if (currentRoute != route) {
                                        navController.navigate(route) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "welcome",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // الشاشة 1: البداية
                        composable("welcome") {
                            WelcomeScreen(
                                onStartClick = {
                                    navController.navigate("home") {
                                        popUpTo("welcome") { inclusive = true }
                                    }
                                }
                            )
                        }

                        // الشاشة 2: الرئيسية
                        composable("home") {
                            HomeScreen(
                                restaurants = restaurants,
                                favoriteIds = favoriteIds,
                                onToggleFavorite = toggleFavorite,
                                onRestaurantClick = { restaurantId ->
                                    navController.navigate("details/$restaurantId")
                                },
                                onNavigateToCategories = {
                                    navController.navigate("categories") {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }

                        // الشاشة 3: التصنيفات
                        composable("categories") {
                            CategoriesScreen(
                                restaurants = restaurants,
                                favoriteIds = favoriteIds,
                                onToggleFavorite = toggleFavorite,
                                onRestaurantClick = { restaurantId ->
                                    navController.navigate("details/$restaurantId")
                                }
                            )
                        }

                        // الشاشة 4: المفضلة
                        composable("favorites") {
                            FavoritesScreen(
                                restaurants = restaurants,
                                favoriteIds = favoriteIds,
                                onToggleFavorite = toggleFavorite,
                                onRestaurantClick = { restaurantId ->
                                    navController.navigate("details/$restaurantId")
                                }
                            )
                        }

                        // الشاشة 5: تفاصيل المطعم
                        composable(
                            route = "details/{restaurantId}",
                            arguments = listOf(navArgument("restaurantId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getInt("restaurantId")
                            val restaurant = restaurants.find { it.id == id }
                            if (restaurant != null) {
                                DetailsScreen(
                                    restaurant = restaurant,
                                    isFavorite = favoriteIds.contains(restaurant.id),
                                    onToggleFavorite = { toggleFavorite(restaurant.id) },
                                    onBackClick = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}