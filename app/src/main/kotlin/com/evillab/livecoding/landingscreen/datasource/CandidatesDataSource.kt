package com.evillab.livecoding.landingscreen.datasource

import com.evillab.livecoding.landingscreen.entities.CandidateEntity
import kotlinx.coroutines.flow.Flow

interface CandidatesDataSource {

    suspend fun loadCandidates(): Flow<CandidateEntity>
}
