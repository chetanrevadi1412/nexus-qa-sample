package com.example.shop

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test

class SearchTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun `searching for a known product shows a result`() {
        SearchRobot(rule).apply {
            search("headphones")
            firstResultShown()
        }
    }

    @Test
    fun emptySearchShowsSuggestions() {
        SearchRobot(rule).search("")
        rule.onNodeWithTag("suggestions").assertIsDisplayed()
    }
}
