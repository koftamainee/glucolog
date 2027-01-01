package com.koftamainee.glucolog.data.xdrip

import android.content.Context
import android.util.Log
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object XdripWatchdog {

    private const val TAG = "XdripWatchdog"
    private const val WORK_NAME = "xdrip_watchdog"
    private const val INTERVAL_MINUTES = 15L
    private const val IDLE_LIMIT_MS = 10 * 60_000L

    @Volatile
    var lastBgReceivedMs: Long = 0L

    fun onBgReceived() {
        lastBgReceivedMs = System.currentTimeMillis()
    }

    fun schedule(context: Context) {
        val request = PeriodicWorkRequestBuilder<XdripWatchdogWorker>(
            INTERVAL_MINUTES,
            TimeUnit.MINUTES,
        ).build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request,
        )
    }

    fun tick(context: Context) {
        val now = System.currentTimeMillis()
        val last = lastBgReceivedMs
        if (last == 0L || now - last > IDLE_LIMIT_MS) {
            Log.d(TAG, "no xdrip bg for ${if (last == 0L) "unknown" else "${(now - last) / 1000}s"}, re-registering")
            XdripBroadcast.register(context)
        }
    }
}
