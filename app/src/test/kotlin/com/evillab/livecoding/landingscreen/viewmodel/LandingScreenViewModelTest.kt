package com.evillab.livecoding.landingscreen.viewmodel

import com.evillab.livecoding.landingscreen.datasource.CandidatesDataSource
import com.evillab.livecoding.landingscreen.datasource.RecruitersDataSource
import com.evillab.livecoding.landingscreen.datasource.RequestsDataSource
import com.evillab.livecoding.landingscreen.datasource.TestCandidatesDataSource
import com.evillab.livecoding.landingscreen.datasource.TestRecruitersDataSource
import com.evillab.livecoding.landingscreen.datasource.TestRequestsDataSource
import com.evillab.livecoding.landingscreen.entities.CandidateEntity
import com.evillab.livecoding.landingscreen.entities.RecruiterEntity
import com.evillab.livecoding.landingscreen.entities.RequestEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Ignore
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description

private const val PENDING_LOAD_IMPLEMENTATION =
    "LandingScreenViewModel.load() is a TODO stub; re-enable once it is implemented"

@OptIn(ExperimentalCoroutinesApi::class)
class LandingScreenViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Ignore(PENDING_LOAD_IMPLEMENTATION)
    @Test
    fun `load requests candidates from data source once`() = runTest {
        val dataSource = FakeCandidatesDataSource()
        val viewModel = viewModelWith(dataSource)

        viewModel.load()
        advanceUntilIdle()

        assertEquals(1, dataSource.loadCalls)
    }

    @Ignore(PENDING_LOAD_IMPLEMENTATION)
    @Test
    fun `load collects every option emitted by data source`() = runTest {
        val options = List(5) { index -> option(index) }
        val dataSource = FakeCandidatesDataSource(options = options)
        val viewModel = viewModelWith(dataSource)

        viewModel.load()
        advanceUntilIdle()

        assertEquals(options, dataSource.emittedOptions)
        assertTrue("Options flow must be collected to completion", dataSource.optionsFlowCompleted)
    }

    @Ignore(PENDING_LOAD_IMPLEMENTATION)
    @Test
    fun `load handles empty options flow`() = runTest {
        val dataSource = FakeCandidatesDataSource(options = emptyList())
        val viewModel = viewModelWith(dataSource)

        viewModel.load()
        advanceUntilIdle()

        assertEquals(1, dataSource.loadCalls)
        assertTrue(dataSource.emittedOptions.isEmpty())
        assertTrue(dataSource.optionsFlowCompleted)
    }

    @Ignore(PENDING_LOAD_IMPLEMENTATION)
    @Test
    fun `each load call requests options again`() = runTest {
        val dataSource = FakeCandidatesDataSource(options = listOf(option(0)))
        val viewModel = viewModelWith(dataSource)

        viewModel.load()
        viewModel.load()
        advanceUntilIdle()

        assertEquals(2, dataSource.loadCalls)
        assertEquals(2, dataSource.emittedOptions.size)
    }

    @Test
    fun `load with test data sources completes without errors`() = runTest {
        // Smoke test: the Test* data sources bound in appModule must work end to end.
        val viewModel = LandingScreenViewModel(
            candidatesDataSource = TestCandidatesDataSource(),
            recruitersDataSource = TestRecruitersDataSource(),
            requestsDataSource = TestRequestsDataSource(),
        )

        viewModel.load()
        advanceUntilIdle()
    }

    private fun viewModelWith(candidatesDataSource: CandidatesDataSource) = LandingScreenViewModel(
        candidatesDataSource = candidatesDataSource,
        recruitersDataSource = EmptyRecruitersDataSource(),
        requestsDataSource = EmptyRequestsDataSource(),
    )

    private fun option(index: Int) = CandidateEntity(
        id = "id-$index",
        name = "name-$index",
        recruiterId = "${index % 10}",
        requestId = "${index % 10}"
    )
}

/**
 * Hand-written fake that records how the ViewModel interacts with the data source.
 */
private class FakeCandidatesDataSource(
    private val options: List<CandidateEntity> = emptyList()
) : CandidatesDataSource {

    var loadCalls = 0
        private set
    val emittedOptions = mutableListOf<CandidateEntity>()
    var optionsFlowCompleted = false
        private set

    override suspend fun loadCandidates(): Flow<CandidateEntity> {
        loadCalls++
        return flow {
            options.forEach { option ->
                emit(option)
                // Recorded only after emit() returns, i.e. once the collector has consumed it.
                emittedOptions += option
            }
            optionsFlowCompleted = true
        }
    }
}

private class EmptyRecruitersDataSource : RecruitersDataSource {
    override suspend fun loadRecruiters(): Flow<RecruiterEntity> = emptyFlow()
}

private class EmptyRequestsDataSource : RequestsDataSource {
    override suspend fun loadRequests(): Flow<RequestEntity> = emptyFlow()
}

/**
 * Replaces Dispatchers.Main (used by viewModelScope) with a test dispatcher.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val testDispatcher: TestDispatcher = UnconfinedTestDispatcher()
) : TestWatcher() {

    override fun starting(description: Description) {
        Dispatchers.setMain(testDispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}
