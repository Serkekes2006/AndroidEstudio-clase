package com.example.semana6_lafija.view

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.semana6_lafija.model.beans.Post
import com.example.semana6_lafija.viewmodel.PostViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun QueryPost(viewModel: PostViewModel, context: Context, nav: NavHostController) {

    var id by remember { mutableStateOf(viewModel.post.id) }
    var userId by remember { mutableStateOf(viewModel.post.userId) }
    var title by remember { mutableStateOf(viewModel.post.title) }
    var body by remember { mutableStateOf(viewModel.post.body) }

    var txtId by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(text = "CONSULTA POST",
            fontSize = 20.sp,
            fontWeight= FontWeight.Bold)

        OutlinedTextField(
            value = txtId,
            label = { Text(text = "Insert Id") },
            placeholder = { Text(text = "Insert Id") },
            onValueChange = {
                txtId=it
            }
        )

        Button(
            onClick = {
                viewModel.viewModelScope.launch(Dispatchers.IO) {
                    viewModel.getPost(txtId.toInt())
                    id=viewModel.post.id
                    userId=viewModel.post.userId
                    title=viewModel.post.title
                    body=viewModel.post.body
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text(text = "Consultar Post")
        }

        Text(text = "Id: $id")
        Text(text = "UserId: $userId")
        Text(text = "Title: $title")
        Text(text = "Body: $body")

        Button(
            onClick = {
               viewModel.insertPost(context,
                   Post(id, userId, title, body))
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text(text = "Grabar Post")
        }

        Button(
            onClick = {
                    nav.navigate("listPost")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)

        ) {
            Text(text = "Listar Posts")
        }

    }



}