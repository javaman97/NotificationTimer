package com.aman.notificationtimer.data

import android.content.Context
import android.os.SystemClock
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.aman.notificationtimer.data.TimerState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


private val Context.dataStore by preferencesDataStore(
    name = "timer_prefs"
)
class TimerRepository(context: Context) {

    private val dataStore = context.dataStore

    companion object{
        private val END_TIME = longPreferencesKey("end_time")
        private val REMAINING_TIME = longPreferencesKey("remaining_time")
        private val RUNNING_TIME = booleanPreferencesKey("running_time")

    }

    val timerState: Flow<TimerState> = dataStore.data.map { preferences ->
        TimerState(
            endTimeMills = preferences[END_TIME] ?: 0L,
            remainingMillis = preferences[REMAINING_TIME] ?: TimerState.Companion.DEFAULT_DURATION,
            isRunning = preferences[RUNNING_TIME] ?: false
        )
    }

    suspend fun getState(): TimerState = timerState.first()

    suspend fun start(duration: Long = TimerState.Companion.DEFAULT_DURATION){
        dataStore.edit { preferences ->
            preferences[END_TIME] = SystemClock.elapsedRealtime()+ duration
            preferences[REMAINING_TIME] = duration
            preferences[RUNNING_TIME] = true
        }
    }

    suspend fun resume(remaining: Long){
        dataStore.edit { preferences ->
            preferences[END_TIME] = SystemClock.elapsedRealtime()+ remaining
            preferences[REMAINING_TIME] = remaining
            preferences[RUNNING_TIME] = true
        }
    }

    suspend fun pause(remaining: Long){
        dataStore.edit { preferences ->
            preferences[REMAINING_TIME] = remaining
            preferences[RUNNING_TIME] = false
        }
    }

    suspend fun reset(){
        dataStore.edit { preferences ->
            preferences[END_TIME] = 0L
            preferences[REMAINING_TIME] = TimerState.Companion.DEFAULT_DURATION
            preferences[RUNNING_TIME] = false
        }
    }

    suspend fun complete(){
        dataStore.edit { preferences ->
            preferences[END_TIME] = 0L
            preferences[REMAINING_TIME] = 0L
            preferences[RUNNING_TIME] = false
        }
    }

}