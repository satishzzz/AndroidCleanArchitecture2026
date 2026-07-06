package com.example.mvvm_demo.temp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun UserListComposable(users: List<MyUser>) {

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        /*items(users) { user ->
            Text(
                text = user.name
            )
        }*/
    }
}