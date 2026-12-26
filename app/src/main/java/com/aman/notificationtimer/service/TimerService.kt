package com.aman.notificationtimer.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.aman.notificationtimer.data.TimerRepository
import com.aman.notificationtimer.data.TimerState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.sync.Mutex
import java.security.Provider

class TimerService : Service() {

    companion object {
        const val ACTION_START = "timer.START"
        const val ACTION_PAUSE = "timer.PAUSE"
        const val ACTION_RESUME = "timer.RESUME"
        const val ACTION_RESET = "timer.RESET"

        const val DEFAULT_DURATION = TimerState.DEFAULT_DURATION
    }

    private lateinit var repository: TimerRepository
    private lateinit var notification: TimerNotification

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val commandMutex = Mutex()

    private val timerJob: Job? = null

    override fun onCreate() {
        super.onCreate()

        repository = TimerRepository(applicationContext)
        notification = TimerNotification(this)

        notification.createChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return super.onStartCommand(intent, flags, startId)

    }

    override fun onBind(p0: Intent?): IBinder? {
        TODO("Not yet implemented")
    }

}