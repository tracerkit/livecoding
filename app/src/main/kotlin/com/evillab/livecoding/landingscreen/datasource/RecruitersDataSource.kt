package com.evillab.livecoding.landingscreen.datasource

import com.evillab.livecoding.landingscreen.entities.RecruiterEntity
import kotlinx.coroutines.flow.Flow

interface RecruitersDataSource {

    suspend fun loadRecruiters(): Flow<RecruiterEntity>
}
