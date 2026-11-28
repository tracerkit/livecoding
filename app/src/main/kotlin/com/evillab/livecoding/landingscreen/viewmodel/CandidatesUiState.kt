package com.evillab.livecoding.landingscreen.viewmodel

import androidx.compose.runtime.Immutable

/**
 * Temporary UI model for a candidate row.
 *
 * Placeholder until the real model is introduced; it mirrors
 * [com.evillab.livecoding.landingscreen.entities.CandidateEntity] with the recruiter and
 * request IDs already resolved to display names.
 */
@Immutable
data class CandidateItem(
    val id: String,
    val name: String,
    val description: String?,
    val recruiterName: String,
    val requestName: String,
)

sealed interface CandidatesUiState {
    data object Loading : CandidatesUiState
    data object Empty : CandidatesUiState
    data class Content(val candidates: List<CandidateItem>) : CandidatesUiState
}