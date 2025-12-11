package com.example.eventmanagement.model

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    @SerializedName("status")
    val status: Int = 0,

    @SerializedName("message")
    val message: String = "",

    @SerializedName("data")
    val data: T? = null,

    @SerializedName("timestamp")
    val timestamp: String = ""
)

// Response untuk operasi tanpa data (delete, update)
data class SimpleResponse(
    @SerializedName("status")
    val status: Int = 0,

    @SerializedName("message")
    val message: String = "",

    @SerializedName("timestamp")
    val timestamp: String = ""
)