package com.evillab.livecoding

import android.app.Application
import com.evillab.livecoding.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class LiveCodingApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@LiveCodingApp)
            modules(appModule)
        }
    }
}
