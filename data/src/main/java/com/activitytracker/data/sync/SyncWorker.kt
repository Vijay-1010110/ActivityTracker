package com.activitytracker.data.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.activitytracker.data.repository.SessionRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val repository: SessionRepository
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val user = FirebaseAuth.getInstance().currentUser ?: return Result.failure()
        val firestore = FirebaseFirestore.getInstance()
        
        val pending = repository.getPendingSync()
        if (pending.isEmpty()) return Result.success()

        return try {
            pending.forEach { session ->
                firestore.collection("users")
                    .document(user.uid)
                    .collection("sessions")
                    .document(session.id)
                    .set(session)
                    .await()
                
                // Mark locally as synced
                repository.upsert(session.copy(synced = true))
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
