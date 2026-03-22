package com.example.github_repos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.github_repos.ui.ReposScreen
import com.example.github_repos.ui.theme.GitHubReposTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main activity for the GitHub Repos app.
 * Annotated with @AndroidEntryPoint to enable Hilt dependency injection.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GitHubReposTheme {
                ReposScreen()
            }
        }
    }
}