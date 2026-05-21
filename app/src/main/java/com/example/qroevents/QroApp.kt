package com.example.qroevents

import android.app.Application
import com.example.qroevents.data.AppDatabase
import com.example.qroevents.data.SeedData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class QroApp : Application() {
    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    val database by lazy { AppDatabase.getInstance(this) }

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch {
            SeedData.seedIfEmpty(database.concertDao())
        }
    }
}