package com.android.biosafe

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private val baseUrl = "http://10.42.173.96:80"

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor ( HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        } ).build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}