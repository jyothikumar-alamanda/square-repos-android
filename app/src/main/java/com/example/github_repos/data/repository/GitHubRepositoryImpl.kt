package com.example.github_repos.data.repository

import com.example.github_repos.data.api.GitHubApi
import com.example.github_repos.data.model.Repository
import javax.inject.Inject

class GitHubRepositoryImpl @Inject constructor(
    private val api: GitHubApi
) : GitHubRepository {
    override suspend fun getOrgRepos(org: String, page: Int): Result<RepoResponse> {
        return try {
            val response = api.getOrgRepos(org, page)
            if (response.isSuccessful) {
                val repos = response.body() ?: emptyList()
                val linkHeader = response.headers()["Link"]
                val nextUrl = parseNextUrl(linkHeader)
                Result.success(RepoResponse(repos, nextUrl))
            } else {
                Result.failure(Exception("API Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun parseNextUrl(linkHeader: String?): String? {
        if (linkHeader == null) return null
        // Example: <https://api.github.com/orgs/square/repos?page=2&per_page=10>; rel="next"
        val links = linkHeader.split(",")
        for (link in links) {
            if (link.contains("rel=\"next\"")) {
                val match = Regex("<(.*?)>").find(link)
                return match?.groupValues?.get(1)
            }
        }
        return null
    }
}