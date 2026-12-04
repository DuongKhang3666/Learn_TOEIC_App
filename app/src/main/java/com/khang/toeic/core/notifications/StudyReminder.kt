package com.khang.toeic.core.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.khang.toeic.MainActivity
import com.khang.toeic.R
import com.khang.toeic.core.data.LearningProgressRepository
import com.khang.toeic.core.data.StudyPlanRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import java.time.Clock
import java.time.Duration
import java.time.ZonedDateTime
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/** Daily study reminder (spec 5.12): one periodic job at the chosen time of day. */
@Singleton
class ReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
    private val clock: Clock,
) {
    fun apply(enabled: Boolean, minuteOfDay: Int) {
        val workManager = WorkManager.getInstance(context)
        if (!enabled) {
            workManager.cancelUniqueWork(WORK_NAME)
            return
        }
        val request = PeriodicWorkRequestBuilder<ReminderWorker>(1, TimeUnit.DAYS)
            .setInitialDelay(delayUntil(minuteOfDay).toMillis(), TimeUnit.MILLISECONDS)
            .build()
        // Re-enqueue so a new time of day takes effect at once.
        workManager.enqueueUniquePeriodicWork(WORK_NAME, ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, request)
    }

    fun delayUntil(minuteOfDay: Int): Duration {
        val now = ZonedDateTime.now(clock)
        var next = now.toLocalDate().atTime(minuteOfDay / 60, minuteOfDay % 60).atZone(clock.zone)
        if (!next.isAfter(now)) next = next.plusDays(1)
        return Duration.between(now, next)
    }

    private companion object {
        const val WORK_NAME = "daily_study_reminder"
    }
}

object ReminderNotifications {
    const val CHANNEL_ID = "study_reminder"
    private const val NOTIFICATION_ID = 1001

    fun createChannel(context: Context) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.reminder_channel),
            NotificationManager.IMPORTANCE_DEFAULT,
        ).apply { description = context.getString(R.string.reminder_channel_desc) }
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    fun canPost(context: Context): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    fun show(context: Context, text: String) {
        if (!canPost(context)) return
        val intent = Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val pending = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_bell)
            .setContentTitle(context.getString(R.string.reminder_title))
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setContentIntent(pending)
            .setAutoCancel(true)
            .build()
        try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
            // Permission revoked between the check and the call.
        }
    }
}

/** Fires once a day; stays quiet when the learner already studied today. */
@HiltWorker
class ReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val progress: LearningProgressRepository,
    private val plan: StudyPlanRepository,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        if (progress.observeStreak().first().activeToday) return Result.success()
        plan.ensurePlan()
        val today = plan.observeToday().first()
        val left = today?.tasks?.count { !it.done } ?: 0
        val streak = progress.observeStreak().first().current
        val text = when {
            left > 0 && streak > 0 -> applicationContext.getString(R.string.reminder_text_streak, left, streak)
            left > 0 -> applicationContext.getString(R.string.reminder_text_tasks, left)
            else -> applicationContext.getString(R.string.reminder_text)
        }
        ReminderNotifications.show(applicationContext, text)
        return Result.success()
    }
}
