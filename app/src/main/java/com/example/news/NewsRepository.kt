package com.example.news

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory


private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .baseUrl("https://newsapi.org/")
    .build()

private val newsApiService = retrofit.create(NewsApi::class.java)

class NewsRepository(private val apiKey: String) {

    suspend fun getTopHeadlines(): NewsResponse {
        return newsApiService.getTopHeadlines(apiKey = apiKey)
    }
}