package com.evillab.livecoding.landingscreen.datasource

import com.evillab.livecoding.landingscreen.entities.RequestEntity
import kotlinx.coroutines.flow.Flow

interface RequestsDataSource {

    suspend fun loadRequests(): Flow<RequestEntity>
}
