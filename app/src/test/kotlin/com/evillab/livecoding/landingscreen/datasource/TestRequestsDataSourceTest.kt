package com.evillab.livecoding.landingscreen.datasource

import kotlinx.coroutines.test.runTest
import org.junit.Test

/**
 * Idempotency tests: repeated calls must return the same requests.
 */
class TestRequestsDataSourceTest {

    private val dataSource = TestRequestsDataSource()

    @Test
    fun `loadRequests returns the same data on repeated calls`() = runTest {
        assertIdempotent { dataSource.loadRequests() }
    }

    @Test
    fun `loadRequests flow emits the same data on repeated collection`() = runTest {
        assertSameFlowReplaysEqualData(dataSource.loadRequests())
    }

    @Test
    fun `loadRequests returns the same data from different instances`() = runTest {
        assertIdempotent { TestRequestsDataSource().loadRequests() }
    }
}
