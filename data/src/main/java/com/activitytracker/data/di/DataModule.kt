package com.activitytracker.data.di

import android.content.Context
import androidx.room.Room
import com.activitytracker.data.local.AppDatabase
import com.activitytracker.data.local.EncryptionManager
import com.activitytracker.data.local.dao.SessionDao
import com.activitytracker.data.local.dao.CategoryDao
import com.activitytracker.data.repository.SessionRepository
import com.activitytracker.data.repository.LocalSessionRepository
import com.activitytracker.data.repository.CategoryRepository
import com.activitytracker.data.repository.LocalCategoryRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
        encryptionManager: EncryptionManager
    ): AppDatabase {
        val passphrase = encryptionManager.getPassphrase()
        val factory = SupportOpenHelperFactory(passphrase)
        
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        )
            .openHelperFactory(factory)
            .build()
    }

    @Provides
    fun provideSessionDao(database: AppDatabase): SessionDao = database.sessionDao()

    @Provides
    fun provideCategoryDao(database: AppDatabase): CategoryDao = database.categoryDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSessionRepository(impl: LocalSessionRepository): SessionRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(impl: LocalCategoryRepository): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: FirebaseAuthRepository): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAiRepository(impl: GeminiAiRepository): AiRepository
}
