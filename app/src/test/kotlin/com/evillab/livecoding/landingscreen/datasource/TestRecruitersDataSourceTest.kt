package com.evillab.livecoding.landingscreen.datasource

import kotlinx.coroutines.test.runTest
import org.junit.Test

/**
 * Idempotency tests: repeated calls must return the same recruiters.
 */
class TestRecruitersDataSourceTest {

    private val dataSource = TestRecruitersDataSource()

    @Test
    fun `loadRecruiters returns the same data on repeated calls`() = runTest {
        assertIdempotent { dataSource.loadRecruiters() }
    }

    @Test
    fun `loadRecruiters flow emits the same data on repeated collection`() = runTest {
        assertSameFlowReplaysEqualData(dataSource.loadRecruiters())
    }

    @Test
    fun `loadRecruiters returns the same data from different instances`() = runTest {
        assertIdempotent { TestRecruitersDataSource().loadRecruiters() }
    }
}
