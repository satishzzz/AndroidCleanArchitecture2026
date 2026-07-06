package com.example.mvvm_demo

import com.example.mvvm_demo.domain.use_case.get_login.GetLoginUseCase
import com.example.mvvm_demo.temp.LoginViewModel
import io.mockk.mockk


import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Before
import org.junit.Test


/*
@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val loginUseCase =
        mockk<GetLoginUseCase>()

    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {
        viewModel = LoginViewModel(
            loginUseCase
        )
    }

    @Test
    fun loginSuccess_updatesUiState() = runTest {

        val user = User(
            id = 1,
            name = "Dhruvi"
        )

        coEvery {
            loginUseCase.loginUser(
                "test@gmail.com",
                "123456"
            )
        } returns user

        viewModel.login(
            "test@gmail.com",
            "123456"
        )

        advanceUntilIdle()

        assertEquals(
            user,
            viewModel.uiState.value.user
        )
    }
}*/
