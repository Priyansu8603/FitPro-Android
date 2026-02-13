package com.example.fitpro.test.utils

import android.content.Context
import androidx.test.platform.app.InstrumentationRegistry
import com.google.gson.Gson
import java.io.IOException

/**
 * Utility for loading mock JSON data from assets folder
 */
object JsonUtils {

    // Make gson public to allow inline functions to access it
    val gson = Gson()

    /**
     * Load JSON string from assets/mock/ folder
     */
    fun loadJsonFromAssets(fileName: String, context: Context = InstrumentationRegistry.getInstrumentation().context): String {
        return try {
            context.assets.open("mock/$fileName").bufferedReader().use { it.readText() }
        } catch (e: IOException) {
            throw RuntimeException("Error loading JSON file: $fileName", e)
        }
    }

    /**
     * Load and parse JSON to object
     */
    inline fun <reified T> loadJsonAs(fileName: String, context: Context = InstrumentationRegistry.getInstrumentation().context): T {
        val jsonString = loadJsonFromAssets(fileName, context)
        return gson.fromJson(jsonString, T::class.java)
    }

    /**
     * Convert object to JSON string
     */
    fun <T> toJson(obj: T): String {
        return gson.toJson(obj)
    }

    /**
     * Parse JSON string to object
     */
    inline fun <reified T> fromJson(json: String): T {
        return gson.fromJson(json, T::class.java)
    }
}
