package com.aman.notificationtimer.data

data class TimerState(
    val endTimeMills:Long = 0L,
    val remainingMillis:Long = DEFAULT_DURATION,
    val isRunning:Boolean = false
){
    companion object{
        const val DEFAULT_DURATION = 5*60*1000L
    }
}