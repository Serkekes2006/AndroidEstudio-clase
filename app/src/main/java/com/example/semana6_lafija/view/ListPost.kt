package com.example.semana6_lafija.view

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.semana6_lafija.viewmodel.PostViewModel


@Composable
fun ListPost(viewModel: PostViewModel, context: Context) {

    var showDialog by remember { mutableStateOf(true) }
    var contadorPost by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        viewModel.getAllPost(context)
        contadorPost = viewModel.getPostCount(context)
    }

    val listaPost = viewModel.listaPost1

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(text = "LISTA DE POSTS",
            fontSize = 20.sp,
            fontWeight= FontWeight.Bold)



        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = true },
                title = { Text(text = "Contador de posts") },
                text = { Text(text = "Total de posts guardados: $contadorPost") },
                confirmButton = {
                    Button(onClick = { showDialog = false }) {
                        Text(text = "Cerrar")
                    }
                }
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(listaPost){
                Card(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .heightIn(min=100.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp)
                    ) {
                        Text(text = "ID: ${it.id} ")
                        Text(text = "USER ID: ${it.userId} ")
                        Text(text = "TITLE: ${it.title} ")
                        Text(text = "BODY: ${it.body}")
                    }
                }
            }
        }

    }


}