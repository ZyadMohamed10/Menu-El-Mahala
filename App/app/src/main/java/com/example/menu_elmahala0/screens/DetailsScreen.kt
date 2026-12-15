package com.example.menu_elmahala0.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.menu_elmahala0.MenuItem
import com.example.menu_elmahala0.R
import com.example.menu_elmahala0.Restaurant
import com.example.menu_elmahala0.ui.theme.LightBlueSurface
import com.example.menu_elmahala0.ui.theme.NavyText
import com.example.menu_elmahala0.ui.theme.SkyBluePrimary
import com.example.menu_elmahala0.ui.theme.WhiteBackground

@Composable
fun DetailsScreen(
    restaurant: Restaurant,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    var selectedCategory by remember { mutableStateOf("الكل") }
    val categoryNames = remember(restaurant.menu) {
        listOf("الكل") + restaurant.menu.map { it.category }
    }

    val displayedCategories = remember(selectedCategory, restaurant.menu) {
        if (selectedCategory == "الكل") restaurant.menu
        else restaurant.menu.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteBackground),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // 1. صورة الغلاف مع أزرار الرجوع والمفضلة
        // 1. صورة الغلاف مع أزرار الرجوع والمفضلة (سترتش بعرض المستطيل بالكامل)
        item(key = "header_image") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(155.dp)
            ) {
                AsyncImage(
                    model = restaurant.imageResId,
                    contentDescription = restaurant.name,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.9f))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = NavyText
                        )
                    }

                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.9f))
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "المفضلة",
                            tint = if (isFavorite) Color.Red else NavyText
                        )
                    }
                }
            }
        }

        // 2. بطاقة المعلومات الأساسية وأزرار الأيقونات الأربع
        item(key = "info_card") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = restaurant.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = NavyText,
                        modifier = Modifier.weight(1f)
                    )

                    Surface(
                        color = LightBlueSurface,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color(0xFFFFB300),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${restaurant.rating} (${restaurant.ratingCount})",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = NavyText
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = restaurant.category,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NavyText.copy(alpha = 0.7f)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = SkyBluePrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = restaurant.address,
                        style = MaterialTheme.typography.bodyMedium,
                        color = NavyText
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // أزرار الأيقونات: تليفون - مابس - فيسبوك - إنستجرام
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // أيقونة التليفون
                    IconActionButton(
                        enabled = restaurant.phone.isNotBlank(),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${restaurant.phone}"))
                            context.startActivity(intent)
                        }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_phone),
                            contentDescription = "اتصال",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    // أيقونة المابس
                    IconActionButton(
                        enabled = restaurant.address.isNotBlank(),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val mapUri = Uri.parse(
                                "geo:0,0?q=${Uri.encode("${restaurant.name} ${restaurant.address}")}"
                            )
                            context.startActivity(Intent(Intent.ACTION_VIEW, mapUri))
                        }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_maps),
                            contentDescription = "الموقع على الخريطة",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    // أيقونة فيسبوك
                    IconActionButton(
                        enabled = restaurant.facebook.isNotBlank(),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val url = normalizeUrl(restaurant.facebook)
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_facebook),
                            contentDescription = "فيسبوك",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    // أيقونة إنستجرام
                    IconActionButton(
                        enabled = restaurant.instagram.isNotBlank(),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val url = normalizeUrl(restaurant.instagram)
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_instagram),
                            contentDescription = "إنستجرام",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = LightBlueSurface,
                thickness = 2.dp
            )
        }

        // 3. شريط تصفية أقسام المنيو
        if (restaurant.menu.isNotEmpty()) {
            item(key = "menu_filter_header") {
                Text(
                    text = "قائمة الطعام (المنيو)",
                    style = MaterialTheme.typography.titleLarge,
                    color = NavyText,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categoryNames, key = { it }) { category ->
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
                            border = null
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // 4. عرض أقسام وأصناف المنيو
            displayedCategories.forEach { menuCategory ->
                item(key = "category_title_${menuCategory.category}") {
                    Text(
                        text = menuCategory.category,
                        style = MaterialTheme.typography.titleMedium,
                        color = NavyText,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 6.dp)
                    )
                }

                items(
                    menuCategory.items,
                    key = { item -> "${menuCategory.category}_${item.name}" }
                ) { menuItem ->
                    MenuItemCard(item = menuItem)
                }
            }
        }
    }
}

@Composable
private fun IconActionButton(
    enabled: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        color = if (enabled) LightBlueSurface else LightBlueSurface.copy(alpha = 0.4f),
        modifier = modifier.height(46.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            content()
        }
    }
}

private fun normalizeUrl(rawUrl: String): String {
    val trimmed = rawUrl.trim()
    return if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
        trimmed
    } else {
        "https://$trimmed"
    }
}

@Composable
private fun MenuItemCard(item: MenuItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = LightBlueSurface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = NavyText
                )
                if (item.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = NavyText.copy(alpha = 0.75f)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Surface(
                color = SkyBluePrimary,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "${item.price} ج.م",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = NavyText,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}