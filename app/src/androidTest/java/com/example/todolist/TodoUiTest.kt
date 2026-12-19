package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.isOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    // Ждём, пока задачи загрузятся из JSON
    private fun waitForTodos() {
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithText("Купить молоко")
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    // 3) Отображаются все 3 задачи из JSON
    @Test
    fun allThreeTodosFromJson_areDisplayed() {
        waitForTodos()
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // 4) Чекбокс переключает статус
    @Test
    fun checkbox_togglesStatus() {
        waitForTodos()
        composeTestRule.onNodeWithTag("checkbox_1").assertIsOff()

        composeTestRule.onNodeWithTag("checkbox_1").performClick()

        composeTestRule.waitUntil(timeoutMillis = 3_000) {
            composeTestRule.onAllNodes(hasTestTag("checkbox_1") and isOn())
                .fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag("checkbox_1").assertIsOn()
    }

    // 5) Навигация List -> Detail -> List
    @Test
    fun navigation_listToDetailAndBack() {
        waitForTodos()

        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithTag("detail_screen").assertIsDisplayed()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()

        composeTestRule.onNodeWithText("Назад").performClick()
        composeTestRule.onNodeWithTag("list_screen").assertIsDisplayed()
    }
}
