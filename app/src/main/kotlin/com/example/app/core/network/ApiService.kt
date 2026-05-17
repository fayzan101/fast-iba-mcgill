package com.example.app.core.network

import retrofit2.http.GET

interface ApiService {
  @GET("example")
  suspend fun getExample(): Unit
}
