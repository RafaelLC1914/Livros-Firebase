package com.rafael.livrosfirebase.view


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import com.rafael.livrosfirebase.datasource.DataSource


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroLivros(navController: NavController){
    var titulo by remember{ mutableStateOf("") }
    var Autor by remember { mutableStateOf("") }
    var Genero by remember { mutableStateOf("") }

    var mensagem by remember { mutableStateOf("") }

    var scope = rememberCoroutineScope()

    //instanciando o banco de dados
    val dataSource = DataSource()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    //Menu de navegação
    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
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
                TopAppBar(title = { Text("Cadastrar Livros") },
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

                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = {navController.navigate("ListaLivros")}) {
                    Icon(Icons.Default.Menu, contentDescription = "Adicionar")
                }
            }
        ){innerPading ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPading),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = {novoTitulo ->
                        titulo = novoTitulo
                    },
                    label = { Text(text = "Titulo do Livro") }
                )
                OutlinedTextField(
                    value = Autor,
                    onValueChange = {novoAutor ->
                        Autor = novoAutor
                    },
                    label = { Text(text = "Autor do Livro ") }
                )
                OutlinedTextField(
                    value = Genero,
                    onValueChange = {novoGenero ->
                        Genero = novoGenero
                    },
                    label = { Text(text = "Genero do Livro ") }
                )
                Button(
                    onClick = {
                        if (titulo.isNotBlank() && Autor.isNotBlank()){
                            dataSource.salvarLivros(
                                titulo,
                                Autor,
                                Genero,
                                onSuccess = {
                                    mensagem = "✅ Livro Cadastrada"
                                },
                                onFailure = {
                                        erro-> mensagem = "❌Erro no Cadastro"
                                }
                            )

                            titulo = ""
                            Autor = ""
                            Genero = ""
                        }
                    }
                ) {
                    Text(text = "Cadastrar Livro")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(text = mensagem)

                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = { navController.navigate("LoginUsuario") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Voltar",

                        )
                }
            }
        }
    }
}