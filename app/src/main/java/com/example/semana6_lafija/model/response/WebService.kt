package com.example.semana6_lafija.model.response

import com.example.semana6_lafija.model.beans.Post
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


interface WebService{

    @GET("posts/{id}")
    suspend fun getPostId(@Path("id") id:Int): Response<Post>

}