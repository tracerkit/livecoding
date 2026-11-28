package com.evillab.livecoding.landingscreen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.evillab.livecoding.landingscreen.datasource.CandidatesDataSource
import com.evillab.livecoding.landingscreen.datasource.RecruitersDataSource
import com.evillab.livecoding.landingscreen.datasource.RequestsDataSource
import com.evillab.livecoding.landingscreen.entities.CandidateEntity
import com.evillab.livecoding.landingscreen.entities.RecruiterEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch

class LandingScreenViewModel(
    private val candidatesDataSource: CandidatesDataSource,
    private val recruitersDataSource: RecruitersDataSource,
    private val requestsDataSource: RequestsDataSource,
) : ViewModel() {

    private val _uiStateFlow: MutableStateFlow<CandidatesUiState> =
        MutableStateFlow(CandidatesUiState.Loading)

    val uiStateFlow: StateFlow<CandidatesUiState> = _uiStateFlow.asStateFlow()

    fun load() {
        viewModelScope.launch {



            //TODO: Change the architectural approach in a way you prefer for the big project
            // collect and combine all data from all data sources then expose to the ui through CandidatesUiState
            // Allowed to create classes, reorganize them
            //

        }
    }
}
