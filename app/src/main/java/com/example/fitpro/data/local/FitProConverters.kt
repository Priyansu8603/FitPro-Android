package com.example.fitpro.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.math.BigDecimal

/**
 * Room type converters for complex types.
 * Handles JSON serialization for lists and BigDecimal conversion.
 */
class FitProConverters {

    private val gson = Gson()

    // ==================== BigDecimal Converters ====================

    @TypeConverter
    fun fromBigDecimal(value: BigDecimal?): String? {
        return value?.toPlainString()
    }

    @TypeConverter
    fun toBigDecimal(value: String?): BigDecimal? {
        return value?.let { BigDecimal(it) }
    }

    // ==================== String List Converters ====================

    @TypeConverter
    fun fromStringList(value: List<String>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        if (value == null) return null
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, type)
    }

    // ==================== Map Converters ====================

    @TypeConverter
    fun fromStringMap(value: Map<String, String>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toStringMap(value: String?): Map<String, String>? {
        if (value == null) return null
        val type = object : TypeToken<Map<String, String>>() {}.type
        return gson.fromJson(value, type)
    }

    @TypeConverter
    fun fromStringListMap(value: Map<String, List<String>>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toStringListMap(value: String?): Map<String, List<String>>? {
        if (value == null) return null
        val type = object : TypeToken<Map<String, List<String>>>() {}.type
        return gson.fromJson(value, type)
    }

    // ==================== Long List Converters ====================

    @TypeConverter
    fun fromLongList(value: List<Long>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toLongList(value: String?): List<Long>? {
        if (value == null) return null
        val type = object : TypeToken<List<Long>>() {}.type
        return gson.fromJson(value, type)
    }

    // ==================== Int List Converters ====================

    @TypeConverter
    fun fromIntList(value: List<Int>?): String? {
        return value?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toIntList(value: String?): List<Int>? {
        if (value == null) return null
        val type = object : TypeToken<List<Int>>() {}.type
        return gson.fromJson(value, type)
    }

    companion object {
        /**
         * Shared Gson instance for use outside of Room
         */
        val sharedGson: Gson = Gson()

        /**
         * Helper to serialize any object to JSON
         */
        fun <T> toJson(obj: T): String = sharedGson.toJson(obj)

        /**
         * Helper to deserialize JSON to object
         */
        inline fun <reified T> fromJson(json: String): T {
            return sharedGson.fromJson(json, T::class.java)
        }

        /**
         * Helper to deserialize JSON to list
         */
        inline fun <reified T> fromJsonList(json: String): List<T> {
            val type = object : TypeToken<List<T>>() {}.type
            return sharedGson.fromJson(json, type)
        }
    }
}
