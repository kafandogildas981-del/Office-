package com.example

import android.app.Application
import com.example.data.PrefsManager
import com.example.data.StudyRepository
import com.example.data.db.AppDatabase
import com.example.notifications.NotificationHelper

class Objectif20App : Application() {
    lateinit var database: AppDatabase
        private set
    lateinit var prefsManager: PrefsManager
        private set
    lateinit var repository: StudyRepository
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getInstance(this)
        prefsManager = PrefsManager(this)
        repository = StudyRepository(database.appDao(), prefsManager)
        NotificationHelper.ensureChannel(this)
    }
}
