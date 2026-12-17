package com.example.menu_elmahala0

import com.google.gson.Gson
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Validates the bundled JSON data: unique IDs, restaurant/menu linkage,
 * existing images and sane prices and ratings.
 */
class DataIntegrityTest {

    private val assetsDir = File("src/main/assets")
    private val drawableDir = File("src/main/res/drawable")

    private lateinit var restaurants: List<RestaurantInfo>
    private lateinit var menus: List<RestaurantMenuEntry>

    @Before
    fun loadData() {
        val gson = Gson()
        restaurants = gson.fromJson(
            File(assetsDir, "restaurants_info.json").readText(Charsets.UTF_8),
            RestaurantInfoResponse::class.java
        ).restaurants
        menus = gson.fromJson(
            File(assetsDir, "restaurants_menus.json").readText(Charsets.UTF_8),
            RestaurantMenusResponse::class.java
        ).menus
    }

    @Test
    fun restaurantIdsAreUnique() {
        assertEquals(restaurants.size, restaurants.map { it.id }.toSet().size)
    }

    @Test
    fun everyMenuBelongsToAnExistingRestaurant() {
        val ids = restaurants.map { it.id }.toSet()
        val orphans = menus.map { it.restaurantId }.filterNot { it in ids }
        assertTrue("Menus without a restaurant: $orphans", orphans.isEmpty())
    }

    @Test
    fun everyRestaurantHasAMenu() {
        val withMenu = menus.filter { it.categories.isNotEmpty() }.map { it.restaurantId }.toSet()
        val missing = restaurants.map { it.id }.filterNot { it in withMenu }
        assertTrue("Restaurants without a menu: $missing", missing.isEmpty())
    }

    @Test
    fun everyRestaurantImageExistsInDrawables() {
        val drawableNames = drawableDir.listFiles().orEmpty().map { it.nameWithoutExtension }.toSet()
        val missing = restaurants.map { it.image }.filterNot { it in drawableNames }
        assertTrue("Missing drawables: $missing", missing.isEmpty())
    }

    @Test
    fun pricesAreNotNegative() {
        val invalid = menus.flatMap { entry ->
            entry.categories.flatMap { it.items }.filter { it.price < 0 }.map { entry.restaurantId to it.name }
        }
        assertTrue("Items with a negative price: $invalid", invalid.isEmpty())
    }

    @Test
    fun ratingsAreWithinRange() {
        val invalid = restaurants.filter { r -> r.rating?.let { it < 0.0 || it > 5.0 } == true }.map { it.id }
        assertTrue("Restaurants with an invalid rating: $invalid", invalid.isEmpty())
    }
}
