package com.evillab.livecoding.landingscreen.datasource

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.toList
import org.junit.Assert.assertEquals

/** Number of repeated calls used by idempotency checks. */
internal const val IDEMPOTENCY_CALLS = 5

/** Calls [load] [calls] times and asserts every collected result is equal. */
internal suspend fun <T> assertIdempotent(
    calls: Int = IDEMPOTENCY_CALLS,
    load: suspend () -> Flow<T>
) {
    assertAllEqual(List(calls) { load().toList() })
}

/** Collects a single Flow instance [calls] times and asserts it replays equal data. */
internal suspend fun <T> assertSameFlowReplaysEqualData(
    flow: Flow<T>,
    calls: Int = IDEMPOTENCY_CALLS
) {
    assertAllEqual(List(calls) { flow.toList() })
}

/** Asserts that every element of [results] equals the first one. */
internal fun <T> assertAllEqual(results: List<T>) {
    val first = results.first()
    results.forEachIndexed { index, result ->
        assertEquals("Result of call #$index differs from call #0", first, result)
    }
}
