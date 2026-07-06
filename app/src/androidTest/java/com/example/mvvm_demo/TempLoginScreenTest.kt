package com.example.mvvm_demo

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.mvvm_demo.temp.TempLoginScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TempLoginScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    // Verify Screen Loads
    @Test
    fun loginScreen_displaysRequiredViews() {

        composeTestRule.setContent {
            TempLoginScreen()
        }
        composeTestRule.onNodeWithTag("email_field").assertExists()
        composeTestRule.onNodeWithTag("password_field").assertExists()

    }
// Enter Email
@Test
fun emailField_acceptsInput() {

    composeTestRule.setContent {
        TempLoginScreen()
    }

    composeTestRule
        .onNodeWithTag("email_field")
        .performTextInput("test@gmail.com")

    composeTestRule
        .onNodeWithTag("email_field")
        .assertTextContains("test@gmail.com")
}
    @Test
    fun passwordField_acceptsInput() {

        composeTestRule.setContent {
            TempLoginScreen()
        }

        composeTestRule
            .onNodeWithTag("password_tag")
            .performTextInput("123456")

        composeTestRule
            .onNodeWithTag("password_tag")
            .assertTextContains("123456")
    }
    @Test
    fun loginButton_isClickable() {

        composeTestRule.setContent {
            TempLoginScreen()
        }

        composeTestRule
            //.onNodeWithText("Login") // instead of onNodeWithTag you can use onNodeWithText but
            // onNodeWithTag is more flexible
            .onNodeWithTag("password_tag")
            .assertHasClickAction()

        composeTestRule
            .onNodeWithTag("password_tag")
            .performClick()
    }
}