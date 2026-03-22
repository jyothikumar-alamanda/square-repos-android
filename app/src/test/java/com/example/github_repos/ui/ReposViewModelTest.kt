package com.example.github_repos.ui

import android.util.Log
import com.example.github_repos.data.model.Repository
import com.example.github_repos.data.repository.GitHubRepository
import com.example.github_repos.data.repository.RepoResponse
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ReposViewModelTest {

    private lateinit var viewModel: ReposViewModel
    private val repository: GitHubRepository = mockk()
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockkStatic(Log::class)
        every { Log.d(any(), any()) } returns 0
        every { Log.e(any(), any()) } returns 0
        every { Log.e(any(), any(), any()) } returns 0
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        unmockkStatic(Log::class)
    }

    @Test
    fun `initial fetchRepos success updates uiState with repos`() = runTest {
        val mockRepos = listOf(
            Repository(1, "Repo 1", "Desc 1", "url1"),
            Repository(2, "Repo 2", "Desc 2", "url2")
        )
        val response = RepoResponse(mockRepos, "next_url")
        coEvery { repository.getOrgRepos("square", 1) } returns Result.success(response)

        viewModel = ReposViewModel(repository)

        val state = viewModel.uiState.value
        assertEquals(mockRepos, state.repos)
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertFalse(state.endOfPaginationReached)
    }

    @Test
    fun `fetchRepos failure updates uiState with error`() = runTest {
        val errorMessage = "Network Error"
        coEvery { repository.getOrgRepos("square", 1) } returns Result.failure(Exception(errorMessage))

        viewModel = ReposViewModel(repository)

        val state = viewModel.uiState.value
        assertTrue(state.repos.isEmpty())
        assertFalse(state.isLoading)
        assertEquals(errorMessage, state.error)
    }

    @Test
    fun `pagination appends repos to existing list`() = runTest {
        // First page
        val repos1 = listOf(Repository(1, "R1", "D1", "u1"))
        coEvery { repository.getOrgRepos("square", 1) } returns Result.success(RepoResponse(repos1, "url2"))
        
        viewModel = ReposViewModel(repository)
        
        // Second page
        val repos2 = listOf(Repository(2, "R2", "D2", "u2"))
        coEvery { repository.getOrgRepos("square", 2) } returns Result.success(RepoResponse(repos2, null))

        viewModel.fetchRepos()

        val state = viewModel.uiState.value
        assertEquals(2, state.repos.size)
        assertEquals("R1", state.repos[0].name)
        assertEquals("R2", state.repos[1].name)
        assertTrue(state.endOfPaginationReached)
    }

    @Test
    fun `toggleLayout updates isGridView state`() = runTest {
        coEvery { repository.getOrgRepos(any(), any()) } returns Result.success(RepoResponse(emptyList(), null))
        
        viewModel = ReposViewModel(repository)
        assertFalse(viewModel.uiState.value.isGridView)

        viewModel.toggleLayout()
        assertTrue(viewModel.uiState.value.isGridView)

        viewModel.toggleLayout()
        assertFalse(viewModel.uiState.value.isGridView)
    }
}