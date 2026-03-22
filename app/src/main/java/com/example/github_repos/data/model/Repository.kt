package com.example.github_repos.data.model

import com.google.gson.annotations.SerializedName

data class Repository(
    val id: Long,
    val name: String,
    val description: String?,
    @SerializedName("html_url") val htmlUrl: String
)