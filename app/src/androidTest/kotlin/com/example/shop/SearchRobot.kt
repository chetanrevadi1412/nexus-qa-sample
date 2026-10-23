package com.example.shop

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.ComposeContentTestRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput

class SearchRobot(private val rule: ComposeContentTestRule) {
    fun search(term: String) {
        rule.onNodeWithTag("search_field").performTextInput(term)
        rule.onNodeWithTag("search_submit").performClick()
    }

    fun firstResultShown() {
        rule.onNodeWithTag("result_0").assertIsDisplayed()
    }
}
