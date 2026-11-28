package com.evillab.livecoding.landingscreen.datasource

import com.evillab.livecoding.landingscreen.entities.RequestEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TestRequestsDataSource : RequestsDataSource {
    override suspend fun loadRequests(): Flow<RequestEntity> =
        flow {
            repeat(10) { it: Int ->
                emit(RequestEntity(id = it.toString(), description = "description"))
            }
        }
}
