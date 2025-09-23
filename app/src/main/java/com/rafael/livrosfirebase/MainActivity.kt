package com.rafael.livrosfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rafael.livrosfirebase.ui.theme.LivrosFirebaseTheme
import com.rafael.livrosfirebase.view.Cadastro
import com.rafael.livrosfirebase.view.CadastroLivros
import com.rafael.livrosfirebase.view.DetalheLivro
import com.rafael.livrosfirebase.view.ListaLivros
import com.rafael.livrosfirebase.view.Login

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivrosFirebaseTheme {
                val navController = rememberNavController()
                NavHost(navController, startDestination = "LoginUsuario") {

                    composable(route = "CadastroLivros") {
                        CadastroLivros(navController)
                    }
                    composable(route = "LoginUsuario") {
                        Login(navController)
                    }
                    composable(route = "CadastroUsuario") {
                        Cadastro(navController)
                    }
                    composable(route = "ListaLivros") {
                        ListaLivros(navController)
                    }
                    composable(route = "DetalhesLivro/{titulo}/{genero}/{autor}") { backStackEntry ->

                        val titulo = backStackEntry.arguments?.getString("titulo") ?: ""
                        val genero = backStackEntry.arguments?.getString("genero") ?: ""
                        val autor = backStackEntry.arguments?.getString("autor") ?: ""

                        DetalheLivro(navController, titulo, autor, genero)
                    }


                }
            }
        }
    }
}