package com.example.eventmanagement.api

import com.example.eventmanagement.model.ApiResponse
import com.example.eventmanagement.model.Event
import com.example.eventmanagement.model.SimpleResponse
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // GET - Ambil semua events
    @GET("event-api-php.php")
    suspend fun getAllEvents(): Response<ApiResponse<List<Event>>>

    // GET - Ambil event berdasarkan ID
    @GET("event-api-php.php")
    suspend fun getEventById(@Query("id") id: Int): Response<ApiResponse<Event>>

    // ✅ TAMBAHKAN FUNCTION BARU INI
    // GET - Ambil events berdasarkan tanggal
    @GET("event-api-php.php")
    suspend fun getEventsByDate(@Query("date") date: String): Response<ApiResponse<List<Event>>>

    // POST - Tambah event baru
    @POST("event-api-php.php")
    suspend fun createEvent(@Body event: Event): Response<ApiResponse<Event>>

    // PUT - Update event
    @PUT("event-api-php.php")
    suspend fun updateEvent(
        @Query("id") id: Int,
        @Body event: Event
    ): Response<SimpleResponse>

    // DELETE - Hapus event
    @DELETE("event-api-php.php")
    suspend fun deleteEvent(@Query("id") id: Int): Response<SimpleResponse>
}