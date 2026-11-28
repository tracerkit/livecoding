package com.evillab.livecoding.di

import com.evillab.livecoding.landingscreen.datasource.CandidatesDataSource
import com.evillab.livecoding.landingscreen.datasource.RecruitersDataSource
import com.evillab.livecoding.landingscreen.datasource.RequestsDataSource
import com.evillab.livecoding.landingscreen.datasource.TestCandidatesDataSource
import com.evillab.livecoding.landingscreen.datasource.TestRecruitersDataSource
import com.evillab.livecoding.landingscreen.datasource.TestRequestsDataSource
import com.evillab.livecoding.landingscreen.viewmodel.LandingScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single<CandidatesDataSource> { TestCandidatesDataSource() }
    single<RecruitersDataSource> { TestRecruitersDataSource() }
    single<RequestsDataSource> { TestRequestsDataSource() }

    viewModelOf(::LandingScreenViewModel)
}
