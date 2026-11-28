package com.evillab.livecoding.landingscreen.datasource

import com.evillab.livecoding.landingscreen.entities.RecruiterEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TestRecruitersDataSource : RecruitersDataSource {
    override suspend fun loadRecruiters(): Flow<RecruiterEntity> =
        flow {
            repeat(10) { it: Int ->
                emit(RecruiterEntity("$it", ""))
            }
        }
}
