package com.evillab.livecoding.di

import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.test.verify.verify

/**
 * Catches missing Koin bindings at test time instead of as a runtime crash.
 */
@OptIn(KoinExperimentalAPI::class)
class KoinModuleTest {

    @Test
    fun `appModule declares every constructor dependency`() {
        // Statically checks each definition's constructor parameters against the module's bindings.
        appModule.verify()
    }
}
