package com.example.github_repos.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.github_repos.data.model.Repository
import com.example.github_repos.data.repository.GitHubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TAG = "REPOS"

@HiltViewModel
class ReposViewModel @Inject constructor(
    private val repository: GitHubRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReposUiState())
    val uiState: StateFlow<ReposUiState> = _uiState.asStateFlow()

    private var currentPage = 1
    private var hasNextPage = true

    init {
        fetchRepos()
    }

    fun fetchRepos() {
        if (_uiState.value.isLoading || !hasNextPage) return

        viewModelScope.launch {
            Log.d(TAG, "REQUEST: Fetching repositories for page: $currentPage")
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            repository.getOrgRepos("square", currentPage)
                .onSuccess { repoResponse ->
                    Log.d(TAG, "RESPONSE: Successfully fetched ${repoResponse.repos.size} repositories for page $currentPage")
                    
                    hasNextPage = repoResponse.nextUrl != null
                    val updatedRepos = _uiState.value.repos + repoResponse.repos
                    
                    _uiState.update { 
                        it.copy(
                            repos = updatedRepos, 
                            isLoading = false,
                            endOfPaginationReached = !hasNextPage
                        ) 
                    }
                    currentPage++
                }
                .onFailure { exception ->
                    Log.e(TAG, "RESPONSE ERROR: Failed to fetch repositories for page $currentPage", exception)
                    _uiState.update { it.copy(error = exception.message ?: "Unknown error", isLoading = false) }
                }
        }
    }

    fun toggleLayout() {
        _uiState.update { it.copy(isGridView = !it.isGridView) }
    }
}

data class ReposUiState(
    val repos: List<Repository> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isGridView: Boolean = false,
    val endOfPaginationReached: Boolean = false
)