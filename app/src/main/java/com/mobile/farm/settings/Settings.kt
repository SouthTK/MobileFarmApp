package com.mobile.farm.settings

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit

val LAST_CITY_KEY = stringPreferencesKey("last_city")
val LATITUDE_KEY = doublePreferencesKey("latitude")
val LONGITUDE_KEY = doublePreferencesKey("longitude")

data class SavedLocation(
    val city: String,
    val latitude: Double,
    val longitude: Double
)

//suspend fun saveLocation(context: Context, city: String, latitude: Double, longitude: Double) {
//    context.dataStore.edit { preferences ->
//        preferences[LAST_CITY_KEY] = city
//        preferences[LATITUDE_KEY] = latitude
//        preferences[LONGITUDE_KEY] = longitude
//    }
//}