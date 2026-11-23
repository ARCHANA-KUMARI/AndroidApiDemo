package com.example.androidapidemo.model

import com.google.gson.annotations.SerializedName

data class Source(
    @SerializedName("id")
    val id: String?,

    @SerializedName("name")
    val name: String?
)
