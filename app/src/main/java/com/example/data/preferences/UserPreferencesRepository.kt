package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.pihuDataStore: DataStore<Preferences> by preferencesDataStore(name = "pihu_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val DELIVERY_LOCATION_ID = stringPreferencesKey("delivery_location_id")
    }

    val languageFlow: Flow<AppLanguage> = context.pihuDataStore.data.map { prefs ->
        when (prefs[Keys.LANGUAGE]) {
            AppLanguage.HI.code -> AppLanguage.HI
            else -> AppLanguage.EN
        }
    }

    val deliveryLocationIdFlow: Flow<String> = context.pihuDataStore.data.map { prefs ->
        prefs[Keys.DELIVERY_LOCATION_ID] ?: "ranchi_834001"
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.pihuDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun setDeliveryLocation(locationId: String) {
        context.pihuDataStore.edit { prefs ->
            prefs[Keys.DELIVERY_LOCATION_ID] = locationId
        }
    }
}
