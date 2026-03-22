package com.example.github_repos.data.repository

import com.example.github_repos.data.model.Repository

data class RepoResponse(
    val repos: List<Repository>,
    val nextUrl: String?
)

interface GitHubRepository {
    suspend fun getOrgRepos(org: String, page: Int): Result<RepoResponse>
}