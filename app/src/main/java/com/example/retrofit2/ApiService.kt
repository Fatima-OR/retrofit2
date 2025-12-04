package com.example.retrofit2

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("posts")
    fun createArticle(@Body article: Article): Call<Article>
}