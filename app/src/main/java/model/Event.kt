package com.example.eventmanagement.model

import com.google.gson.annotations.SerializedName

data class Event(
    @SerializedName("id")
    val id: Int = 0,

    @SerializedName("title")
    val title: String = "",

    @SerializedName("date")
    val date: String = "",

    @SerializedName("time")
    val time: String = "",

    @SerializedName("location")
    val location: String = "",

    @SerializedName("description")
    val description: String = "",

    @SerializedName("capacity")
    val capacity: Int = 0,

    @SerializedName("status")
    val status: String = "",

    @SerializedName("created_at")
    val createdAt: String = "",

    @SerializedName("updated_at")
    val updatedAt: String = ""
)