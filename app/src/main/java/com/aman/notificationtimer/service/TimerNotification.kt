package com.aman.notificationtimer.service


import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.sip.SipErrorCode
import android.os.Build
import androidx.core.app.NotificationCompat
import com.aman.notificationtimer.MainActivity
import com.aman.notificationtimer.R
import java.util.Timer

class TimerNotification(private val context: Context){

    companion object {
        const val CHANNEL_ID = "counter_timer"
        const val NOTIFICATION_ID = 101
    }

    private  val manager = context.getSystemService(NotificationManager::class.java)

    fun createChannel(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Counter_Timer",
                NotificationManager.IMPORTANCE_LOW
            )
            manager.createNotificationChannels(channel)
        }
    }

    private fun servicePendingIntent(
        action: String,
        requestCode: Int,
    ): PendingIntent {
        val intent = Intent(context, TimerService::class.java).apply {
            this.action = action
        }

        return PendingIntent.getService(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

    }

    fun build(remaining:Long, running: Boolean): Notification{
        val totalSeconds = (remaining/1000L).coerceAtLeast(0)
        val minutes = totalSeconds/60
        val seconds = totalSeconds % 60

        val time = "%02d:%02d".format(minutes,seconds)

        val openIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_timer)
            .setContentTitle("Countdown Timer")
            .setContentText("Remaining: $time")
            .setContentIntent(openIntent)
            .setOnlyAlertOnce(true)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)

        if(running){
            builder.addAction(
                android.R.drawable.ic_media_pause,
                "Pause",
                servicePendingIntent(TimerService.ACTION_PAUSE,1)
            )
        }else{
            builder.addAction(
                android.R.drawable.ic_media_play,
                "Resume",
                servicePendingIntent(TimerService.ACTION_RESUME,2)
            )
        }

        builder.addAction(
            android.R.drawable.ic_menu_close_clear_cancel,
            "Reset",
            servicePendingIntent(TimerService.ACTION_RESET,3)
        )

        return builder.build()

    }

    fun update(remaining: Long, running: Boolean){
        manager.notify(
            NOTIFICATION_ID,
            build(remaining,running)
        )
    }

}