package com.rafael.livrosfirebase.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.rpc.context.AttributeContext
import com.rafael.livrosfirebase.datasource.Authentication
import com.rafael.livrosfirebase.datasource.DataSource
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaLivros(navController: NavController){
    val dataSource = DataSource()
    var listaLivros by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }

    var scope = rememberCoroutineScope()
    val Auth = Authentication()
    //Carregar lista ao abrir a tela
    LaunchedEffect(Unit) {
        dataSource.listarLivros(

            onResult = { livros -> listaLivros = livros },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }
    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    //Menu de navegação
    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {

                NavigationDrawerItem(
                    label = { Text("Usuário", fontWeight = FontWeight.Bold) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text(Auth.user?.email.toString()) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text( "Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "")} ,
                    onClick = {
                        Auth.logout()
                        navController.navigate("LoginUsuario")
                    }
                )

                Text(text = "Menu do app Livros", modifier = Modifier.padding(16.dp))
                HorizontalDivider()
                NavigationDrawerItem(
                    label = {Text(text = "Lista de Livros")},
                    selected =  false,
                    onClick = {navController.navigate("ListaLivros")}
                )
                NavigationDrawerItem(
                    label = {Text(text = "Cadastro de Livros")},
                    selected =  false,
                    onClick = {navController.navigate("CadastroLivros")}
                )
            }
        }
    ){


        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Lista Livros") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Blue,
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                DrawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Icone do Menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp))
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    //Text("Rodapé")
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("CadastroLivros") }) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar")
                }
            }

        ) { innerPadding ->

            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(listaLivros) { titulo ->
                        val t = titulo["titulo"] as? String ?: "titulo"
                        val a = titulo["autor"] as? String ?: "Autor"
                        val g = titulo["genero"] as? String ?: "Genero"
                        Row(modifier = Modifier.padding(start = 10.dp, top = 10.dp, end = 10.dp)){
                            Text("📌 $t", fontWeight = FontWeight.Bold)

                            IconButton(
                                onClick = {
                                    dataSource.deletarLivro(titulo["livro"].toString())
                                    navController.navigate("ListaLivros")
                                }
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Icone para apagar um livro",
                                    tint = Color.Red,
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            IconButton(
                                onClick = {

                                    navController.navigate("DetalhesLivro/$t/$g/$a")
                                },
                                modifier = Modifier.padding(0.dp)
                            ) {
                                Icon(Icons.Default.Info, contentDescription = "Icone para detalhe de um livro",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(24.dp).padding(0.dp)
                                )
                            }


                        }
                        Row(modifier = Modifier.padding(start = 35.dp, top = 0.dp, end = 10.dp, bottom = 10.dp)){
                            Text("Autor: $a")

                        }
                        Row(modifier = Modifier.padding(start = 35.dp, top = 0.dp, end = 10.dp, bottom = 10.dp)){
                            Text("Genero: $g")

                        }

                        HorizontalDivider()

                    }
                }

                Text(text = mensagem, modifier = Modifier.padding(8.dp))
            }
        }
    }
}