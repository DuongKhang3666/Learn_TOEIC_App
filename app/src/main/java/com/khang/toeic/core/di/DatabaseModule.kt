package com.khang.toeic.core.di

import android.content.Context
import androidx.room.Room
import com.khang.toeic.core.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, AppDatabase.NAME).build()

    @Provides fun contentDao(db: AppDatabase) = db.contentDao()
    @Provides fun questionDao(db: AppDatabase) = db.questionDao()
    @Provides fun testDao(db: AppDatabase) = db.testDao()
    @Provides fun vocabDao(db: AppDatabase) = db.vocabDao()
    @Provides fun grammarDao(db: AppDatabase) = db.grammarDao()
    @Provides fun swTaskDao(db: AppDatabase) = db.swTaskDao()
    @Provides fun roadmapDao(db: AppDatabase) = db.roadmapDao()
    @Provides fun attemptDao(db: AppDatabase) = db.attemptDao()
    @Provides fun mistakeDao(db: AppDatabase) = db.mistakeDao()
    @Provides fun bookmarkDao(db: AppDatabase) = db.bookmarkDao()
    @Provides fun vocabCardDao(db: AppDatabase) = db.vocabCardDao()
    @Provides fun swResponseDao(db: AppDatabase) = db.swResponseDao()
    @Provides fun dictationDao(db: AppDatabase) = db.dictationDao()
    @Provides fun unitProgressDao(db: AppDatabase) = db.unitProgressDao()
    @Provides fun planDao(db: AppDatabase) = db.planDao()
    @Provides fun dailyStatDao(db: AppDatabase) = db.dailyStatDao()
    @Provides fun practiceScoreDao(db: AppDatabase) = db.practiceScoreDao()
}
