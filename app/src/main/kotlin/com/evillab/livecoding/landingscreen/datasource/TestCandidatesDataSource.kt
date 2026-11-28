package com.evillab.livecoding.landingscreen.datasource

import com.evillab.livecoding.landingscreen.entities.CandidateEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.util.UUID
import kotlin.math.absoluteValue

class TestCandidatesDataSource : CandidatesDataSource {
    override suspend fun loadCandidates(): Flow<CandidateEntity> =
        flow {
            repeat(CANDIDATES_AMOUNT) { it: Int ->
                val id = "${UUID.nameUUIDFromBytes(ByteArray(1) { it.toByte() })}"
                val name = "name $it"
                val categoryId = it % 10
                emit(
                    CandidateEntity(
                        id = id,
                        name = name,
                        recruiterId = "$categoryId",
                        requestId = (categoryId - 9.0).absoluteValue.toInt().toString()
                    )
                )
            }
        }

    private companion object {
        private const val CANDIDATES_AMOUNT = 100
    }
}
