package com.example.menu_elmahala0

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Rule
import org.junit.Test

class RestaurantAppTest {

    @get:Rule
    val composeTestRule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity> =
        createAndroidComposeRule<MainActivity>()

    // دالة لتأخير الوقت بين كل خطوة والتانية (ثانيتين) عشان تشوفها بوضوح
    private fun pause(millis: Long = 2000) {
        composeTestRule.waitForIdle()
        Thread.sleep(millis)
    }

    private fun navigateFromWelcomeToHome() {
        pause(1500)
        composeTestRule.onAllNodes(hasClickAction()).onFirst().performClick()
        pause(2000)
    }

    @Test
    fun verifyHomeScreenLoadsAndDisplays27Restaurants() {
        navigateFromWelcomeToHome()

        composeTestRule.onNodeWithText("منيو المحلة").assertIsDisplayed()
        composeTestRule.onNodeWithText("27 مطعم").assertIsDisplayed()
        pause(1500)
    }

    @Test
    fun verifySearchAndNavigationToDetailsScreen() {
        navigateFromWelcomeToHome()

        // 1. الكتابة في خانة البحث
        composeTestRule.onNodeWithText("ابحث عن مطعم أو أكلة...")
            .performTextInput("لذيذ")
        pause(2000)

        // 2. الضغط على كارت المطعم (نختار العنصر الأخير لأن الأول هو خانة البحث)
        composeTestRule.onNodeWithText("1 مطعم").assertIsDisplayed()
        composeTestRule.onAllNodesWithText("لذيذ", substring = true)
            .onLast()
            .performClick()
        pause(2000)

        // 3. التأكد من فتح شاشة التفاصيل وظهور عنوان المطعم
        composeTestRule.onNodeWithText("شارع الجيش", substring = true)
            .assertIsDisplayed()
        pause(1500)
    }

    @Test
    fun verifyNavigationToCategoriesScreen() {
        navigateFromWelcomeToHome()

        // الضغط على التاب السفلي الخاص بالتصنيفات
        composeTestRule.onNode(
            hasText("التصنيفات") and SemanticsMatcher.expectValue(
                androidx.compose.ui.semantics.SemanticsProperties.Role,
                androidx.compose.ui.semantics.Role.Tab
            )
        ).performClick()
        pause(2000)

        // التأكد من أن التاب أصبح محدداً (Selected) وأننا انتقلنا لشاشة التصنيفات بنجاح
        composeTestRule.onNode(
            hasText("التصنيفات") and isSelected()
        ).assertIsDisplayed()
        pause(1500)
    }
}