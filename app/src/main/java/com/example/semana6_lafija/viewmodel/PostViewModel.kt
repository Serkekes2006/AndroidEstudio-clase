package com.example.semana6_lafija.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.semana6_lafija.model.beans.Post
import com.example.semana6_lafija.model.client.RetrofitClient
import com.example.semana6_lafija.model.db.OpenHelper

class PostViewModel: ViewModel() {

    var post: Post= Post(1,1,"","")
    var listaPost1: List<Post> by mutableStateOf(emptyList())

    suspend fun getPost(id:Int){
        val response= RetrofitClient.webService.getPostId(id)
        if(response.body()!=null)
            post=response.body()!!
    }

    fun insertPost(context: Context,pos:Post){
        val dbHelper= OpenHelper(context)
        val saved = dbHelper.newPost(pos)

        if (saved) {
            val prefs = context.getSharedPreferences("posts_prefs", Context.MODE_PRIVATE)
            val contadorActual = prefs.getInt("contador_posts1", 0)
            prefs.edit().putInt("contador_posts1", contadorActual + 1).apply()
        }
    }

    fun getAllPost(context: Context){
        val dbHelper= OpenHelper(context)
        listaPost1=dbHelper.getAllPost()
    }

    fun getPostCount(context: Context): Int {
        val prefs = context.getSharedPreferences("posts_prefs", Context.MODE_PRIVATE)
        return prefs.getInt("contador_posts1", 0)
    }




}