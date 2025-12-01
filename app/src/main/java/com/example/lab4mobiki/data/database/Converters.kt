package com.example.lab4mobiki.data.database

import androidx.room.TypeConverter
import com.example.lab4mobiki.data.model.Mission
import com.example.lab4mobiki.data.model.Position
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()
    
    @TypeConverter
    fun fromPosition(position: Position?): String? {
        return position?.let { gson.toJson(it) }
    }
    
    @TypeConverter
    fun toPosition(positionString: String?): Position? {
        return positionString?.let {
            gson.fromJson(it, Position::class.java)
        }
    }
    
    @TypeConverter
    fun fromMissionList(missions: List<Mission>?): String? {
        return missions?.let { gson.toJson(it) }
    }
    
    @TypeConverter
    fun toMissionList(missionsString: String?): List<Mission>? {
        return missionsString?.let {
            val listType = object : TypeToken<List<Mission>>() {}.type
            gson.fromJson(it, listType)
        }
    }
    
    @TypeConverter
    fun fromStringList(value: List<String>?): String? {
        return value?.let { gson.toJson(it) }
    }
    
    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        return value?.let {
            val listType = object : TypeToken<List<String>>() {}.type
            gson.fromJson(it, listType)
        }
    }
}

