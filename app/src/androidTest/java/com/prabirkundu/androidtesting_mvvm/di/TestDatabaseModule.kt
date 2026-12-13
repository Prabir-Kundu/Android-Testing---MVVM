package com.prabirkundu.androidtesting_mvvm.di

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider

import com.prabirkundu.androidtestingbasic.RoomDB.ProductDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton


@Module
@TestInstallIn(components = [SingletonComponent::class], replaces = [DatabaseModule::class])
class TestDatabaseModule {
    @Singleton
    @Provides
    fun providerTestProductDatabase(@ApplicationContext context: Context): ProductDatabase{
        return Room.inMemoryDatabaseBuilder(
            context,
            ProductDatabase::class.java
        ).allowMainThreadQueries().build()
    }
}