package com.aman.notificationtimer

import android.content.Context
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore


private val Context.dataStore by preferencesDataStore(
    name = "timer_prefs"
)
class TimerRepository(context: Context) {

    private val dataStore = context.dataStore

    companion object{
        private val END_TIME = longPreferencesKey("end_time")
        private val REMAINING_TIME = longPreferencesKey("remaining_time")
        private val RUNNING_TIME = longPreferencesKey("running_time")

    }



}