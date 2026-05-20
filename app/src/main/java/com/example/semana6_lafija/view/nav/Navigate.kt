package com.example.semana6_lafija.view.nav

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.semana6_lafija.view.ListPost
import com.example.semana6_lafija.view.QueryPost
import com.example.semana6_lafija.viewmodel.PostViewModel

@Composable
fun Navigate(viewModel: PostViewModel,context: Context) {

    val recordarPantalla= rememberNavController()

    NavHost(navController = recordarPantalla, startDestination = "home") {
        composable("home") { QueryPost(viewModel,context,recordarPantalla) }
        composable("listPost") { ListPost(viewModel,context) }
    }

}