package com.prabirkundu.androidtestingbasic.RoomDB

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import com.prabirkundu.androidtesting_mvvm.utils.RatingConverter

@Database(entities = [ProductsListItems:: class], version = 1,exportSchema = false)
@TypeConverters(RatingConverter::class)
abstract class ProductDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}