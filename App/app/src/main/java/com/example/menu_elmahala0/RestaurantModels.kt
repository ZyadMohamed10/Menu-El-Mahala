package com.example.menu_elmahala0

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// نماذج الملف الأول (البيانات الأساسية)
data class RestaurantInfoResponse(
    val restaurants: List<RestaurantInfo>
)

data class RestaurantInfo(
    val id: Int,
    val name: String,
    val image: String,
    val category: String,
    val rating: Double?,       // تمت إضافة ؟ لقبول null
    val ratingCount: Int?,     // تمت إضافة ؟ لقبول null
    val address: String = "",
    val phone: String = "",
    val facebook: String = "",
    val instagram: String = ""
)

// نماذج الملف الثاني (المنيو)
data class RestaurantMenusResponse(
    val menus: List<RestaurantMenuEntry>
)

data class RestaurantMenuEntry(
    val restaurantId: Int,
    val categories: List<MenuCategory>
)

// النموذج الموحد المستخدم في كافة شاشات التطبيق
data class Restaurant(
    val id: Int,
    val name: String,
    val image: String,
    val imageResId: Int,       // معرف المصدر الصوري المباشر لتجنب getIdentifier في الـ UI
    val category: String,
    val rating: Double,        // يظل Double لتجنب تعديل باقي الشاشات (سيأخذ 0.0 إذا كان null)
    val ratingCount: Int,      // يظل Int لتجنب تعديل باقي الشاشات (سيأخذ 0 إذا كان null)
    val address: String,
    val phone: String,
    val facebook: String,
    val instagram: String,
    val menu: List<MenuCategory>
)

data class MenuCategory(
    val category: String,
    val items: List<MenuItem>
)

data class MenuItem(
    val name: String,
    val description: String,
    val price: Double          // تم التعديل من Int إلى Double لقبول الكسور مثل 8.5
)

private val sharedGson = Gson()

// دالة قراءة ودمج الملفين معاً
fun loadRestaurantsFromAssets(context: Context): List<Restaurant> {
    return try {
        val infoJson = context.assets.open("restaurants_info.json")
            .bufferedReader().use { it.readText() }
        val infoList = sharedGson.fromJson(infoJson, RestaurantInfoResponse::class.java).restaurants

        val menusJson = context.assets.open("restaurants_menus.json")
            .bufferedReader().use { it.readText() }
        val menusMap = sharedGson.fromJson(menusJson, RestaurantMenusResponse::class.java)
            .menus.associateBy { it.restaurantId }

        infoList.map { info ->
            val resId = getDrawableIdByName(info.image)
            Restaurant(
                id = info.id,
                name = info.name,
                image = info.image,
                imageResId = resId,
                category = info.category,
                rating = info.rating ?: 0.0,           // تحويل آمن من null إلى 0.0
                ratingCount = info.ratingCount ?: 0,   // تحويل آمن من null إلى 0
                address = info.address,
                phone = info.phone,
                facebook = info.facebook,
                instagram = info.instagram,
                menu = menusMap[info.id]?.categories ?: emptyList()
            )
        }
    } catch (e: Exception) {
        e.printStackTrace()
        emptyList()
    }
}

fun getDrawableIdByName(imageName: String): Int {
    val cleanName = imageName.trim().lowercase().replace(" ", "_")
    return when (cleanName) {
        "akl_zaman" -> R.drawable.akl_zaman
        "anbkah" -> R.drawable.anbkah
        "avatar_sushi" -> R.drawable.avatar_sushi
        "banino" -> R.drawable.banino
        "chickers" -> R.drawable.chickers
        "deli_box" -> R.drawable.deli_box
        "dota" -> R.drawable.dota
        "dozen" -> R.drawable.dozen
        "el_abshalmy_el_shami" -> R.drawable.el_abshalmy_el_shami
        "el_baghl" -> R.drawable.el_baghl
        "el_keera" -> R.drawable.el_keera
        "fatboy" -> R.drawable.fatboy
        "gawdat_kitchen" -> R.drawable.gawdat_kitchen
        "genghiz" -> R.drawable.genghiz
        "huff_puff" -> R.drawable.huff_puff
        "jack_and_the_box" -> R.drawable.jack_and_the_box
        "karam_el_souri" -> R.drawable.karam_el_souri
        "ketchup" -> R.drawable.ketchup
        "latez" -> R.drawable.latez
        "malaky_eskndria" -> R.drawable.malaky_eskndria
        "munch_box" -> R.drawable.munch_box
        "papa_kufta" -> R.drawable.papa_kufta
        "sawabe" -> R.drawable.sawabe
        "shamiano" -> R.drawable.shamiano
        "tastro" -> R.drawable.tastro
        "the_bun" -> R.drawable.the_bun
        "welcome_screen", "welcomescreen" -> R.drawable.welcomescreen
        "world_burger" -> R.drawable.world_burger
        else -> android.R.drawable.ic_menu_gallery
    }
}

fun getDrawableIdByName(context: Context, imageName: String): Int {
    return getDrawableIdByName(imageName)
}

// دوال حفظ واسترجاع المفضلة على الجهاز
private const val PREFS_NAME = "menu_elmahala_prefs"
private const val KEY_FAVORITE_IDS = "favorite_restaurant_ids"

fun saveFavoriteIds(context: Context, favoriteIds: Set<Int>) {
    val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    val jsonString = sharedGson.toJson(favoriteIds.toList())
    prefs.edit().putString(KEY_FAVORITE_IDS, jsonString).apply()
}

fun loadFavoriteIds(context: Context): Set<Int> {
    return try {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonString = prefs.getString(KEY_FAVORITE_IDS, null) ?: return emptySet()
        val type = object : TypeToken<List<Int>>() {}.type
        val list: List<Int> = sharedGson.fromJson(jsonString, type) ?: emptyList()
        list.toSet()
    } catch (e: Exception) {
        e.printStackTrace()
        emptySet()
    }
}