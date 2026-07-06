package com.example.mvvm_demo

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.mvvm_demo.temp.MyUser
import com.example.mvvm_demo.temp.UserListComposable
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserListComposableTest {

    @get:Rule
    val composeRule = createComposeRule()

    // Test 1: Verify List Items Are Displayed
    @Test
    fun usersAreDisplayed() {

        val users = listOf(
            MyUser(1, "Dhruvi"),
            MyUser(2, "Rahul")
        )

        composeRule.setContent {
            UserListComposable(users)
        }

        composeRule
            .onNodeWithText("Dhruvi")
            .assertExists()

        composeRule
            .onNodeWithText("Rahul")
            .assertExists()
    }

    //Test 2: Verify Item Count
    @Test
    fun verifyItemCount() {
        composeRule
            .onAllNodes(hasText("Dhruvi"))
            .assertCountEquals(1)
    }

    // Test 3: Scroll to Item, Imagine API returns 100 users.
    @Test
    fun scrollToLastUser() {

        val users = listOf(
            MyUser(1, "Dhruvi"),
            MyUser(2, "Rahul"),
            MyUser(100, "User 100")
        )
        composeRule.setContent {
            UserListComposable(users)
        }

        composeRule
            .onNodeWithTag("users_list")
            .performScrollToNode(
                hasText("User 100")
            )

        composeRule
            .onNodeWithText("User 100")
            .assertIsDisplayed()
    }
}