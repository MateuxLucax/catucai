package dev.mateux.catucai.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dev.mateux.catucai.CatucaiApplication

class UploadWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val brewId = WorkManagerUploadQueue.brewId(inputData) ?: return Result.failure()
        val container = (applicationContext as CatucaiApplication).container
        return when (container.uploadRunner.run(brewId)) {
            UploadOutcome.SUCCESS -> Result.success()
            UploadOutcome.RETRY -> Result.retry()
            UploadOutcome.FAILURE -> Result.failure()
        }
    }
}
