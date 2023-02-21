package com.ui.networkworker

import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Api {
    fun getInstace(): IPost {
        val retrofit = Retrofit.Builder()
            .baseUrl("http://www.nbrb.by/api/exrates/")
            .addConverterFactory(GsonConverterFactory.create())//конвертер ответа
            .addCallAdapterFactory(CoroutineCallAdapterFactory())//корутина для обработки запроса
            .build()
        return retrofit.create(IPost::class.java)
    }
}