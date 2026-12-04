package com.khang.toeic.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.time.Clock

/** Injecting [Clock] keeps "today" and timestamps testable. */
@Module
@InstallIn(SingletonComponent::class)
object TimeModule {
    @Provides fun clock(): Clock = Clock.systemDefaultZone()
}
