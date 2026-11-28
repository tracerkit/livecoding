package com.evillab.livecoding.landingscreen.datasource

import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Idempotency tests: repeated calls must return the same candidates.
 */
class TestCandidatesDataSourceTest {

    private val dataSource = TestCandidatesDataSource()

    @Test
    fun `loadCandidates returns the same data on repeated calls`() = runTest {
        assertIdempotent { dataSource.loadCandidates() }
    }

    @Test
    fun `loadCandidates flow emits the same data on repeated collection`() = runTest {
        assertSameFlowReplaysEqualData(dataSource.loadCandidates())
    }

    @Test
    fun `loadCandidates returns the same data from different instances`() = runTest {
        assertIdempotent { TestCandidatesDataSource().loadCandidates() }
    }

    @Test
    fun `loadCandidates returns the requested amount on every call`() = runTest {
        repeat(IDEMPOTENCY_CALLS) {
            assertEquals(AMOUNT, dataSource.loadCandidates().toList().size)
        }
    }

    @Test
    fun `loadCandidates recruiter and request ids are the same on repeated calls`() = runTest {
        val results = List(IDEMPOTENCY_CALLS) {
            dataSource.loadCandidates().toList().map { it.recruiterId to it.requestId }
        }

        assertAllEqual(results)
    }

    private companion object {
        const val AMOUNT = 100
    }
}
