package com.example.mvvm_demo.presentation.navigation

sealed interface Screen {
    val route: String

    data object CoinListScreen : Screen {
        override val route: String = "coin_list_screen"
    }

    data object CoinDetailScreen : Screen {
        override val route: String = "coin_detail_screen"
    }

    data object LoginScreen : Screen {
        override val route: String = "login_screen"
    }
}