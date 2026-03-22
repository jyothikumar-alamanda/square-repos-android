package com.example.github_repos.data.api

import com.example.github_repos.data.model.Repository
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GitHubApi {
    @GET("orgs/{org}/repos")
    suspend fun getOrgRepos(
        @Path("org") org: String,
        @Query("page") page: Int
    ): Response<List<Repository>>

    companion object {
        const val BASE_URL = "https://api.github.com/"
    }
}