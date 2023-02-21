package com.ui.networkworker

import kotlinx.coroutines.Deferred
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface IPost {
    @GET("currencies") //определяем типы запросов,которые будем отправлять
    fun getPostsAsync(): Deferred<Response<Array<Post>>>

    @GET("currencies/{cur_id}")
    fun getPostAsync(@Path("cur_id") id: Int): Deferred<Response<Post>>
}