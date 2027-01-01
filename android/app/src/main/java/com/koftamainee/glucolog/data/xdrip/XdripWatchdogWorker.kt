package com.koftamainee.glucolog.data.xdrip

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class XdripWatchdogWorker(
    context: Context,
    params: WorkerParameters,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        XdripWatchdog.tick(applicationContext)
        return Result.success()
    }
}
