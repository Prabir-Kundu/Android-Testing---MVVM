package com.prabirkundu.androidtesting_mvvm.utils

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.prabirkundu.androidtesting_mvvm.models.Rating

class RatingConverter {
    @TypeConverter
    fun fromRating(rating: Rating?): String? {
        return Gson().toJson(rating)
    }

    @TypeConverter
    fun toRating(value: String?): Rating? {
        return value?.let {
            Gson().fromJson(it, Rating::class.java)
        }
    }
}