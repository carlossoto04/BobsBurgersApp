package com.example.bobsburgersapp

import com.google.gson.annotations.SerializedName

data class Character(
    val id: Int,
    val name: String,
    val gender: String?,
    val image: String?,
    @SerializedName("firstEpisode") val firstEpisode: String?
)