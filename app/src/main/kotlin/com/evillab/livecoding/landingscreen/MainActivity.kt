package com.evillab.livecoding.landingscreen

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.evillab.livecoding.landingscreen.ui.CandidatesScreen
import com.evillab.livecoding.landingscreen.ui.LiveCodingApplicationTheme
import com.evillab.livecoding.landingscreen.ui.previewCandidates
import com.evillab.livecoding.landingscreen.viewmodel.CandidatesUiState
import com.evillab.livecoding.landingscreen.viewmodel.LandingScreenViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val viewModel: LandingScreenViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel.load()
        setContent {
            LiveCodingApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val state by viewModel.uiStateFlow.collectAsStateWithLifecycle(CandidatesUiState.Loading)
                    CandidatesScreen(
                        state = state,
                        onCandidateClick = { candidate ->
                            Toast.makeText(this, candidate.name, Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}
