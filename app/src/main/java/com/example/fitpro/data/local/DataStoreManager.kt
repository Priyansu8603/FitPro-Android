package com.example.fitpro.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.fitpro.data.network.dto.authenticationDto.LoginResponseDto
import com.example.fitpro.data.network.dto.profileDto.CachedProfileDto
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "dataStore"
)

class DataStoreManager @Inject constructor(
    @ApplicationContext private val context: Context
) {


    companion object {
        val ACCESS_TOKEN = stringPreferencesKey("accessToken")
        val REFRESH_TOKEN = stringPreferencesKey("refreshToken")
        val NAME = stringPreferencesKey("name")
        val EMAIL = stringPreferencesKey("email")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onBoardingCompleted")

        val PROFILE_URL = stringPreferencesKey("profileUrl")
    }

    /* ---------------------------------- */
    /* ----------- OBSERVERS ------------ */
    /* ---------------------------------- */

    fun accessTokenFlow(): Flow<String> =
        context.dataStore.data.map {
            it[ACCESS_TOKEN] ?: ""
        }

    fun refreshTokenFlow(): Flow<String> =
        context.dataStore.data.map {
            it[REFRESH_TOKEN] ?: ""
        }

    fun onBoardingCompletedFlow(): Flow<Boolean> =
        context.dataStore.data.map {
            it[ONBOARDING_COMPLETED] ?: false
        }

    suspend fun getCachedProfile(): CachedProfileDto? {
        val prefs = context.dataStore.data.first()

        val name = prefs[NAME]
        val email = prefs[EMAIL]
        val imageUrl = prefs[PROFILE_URL]

        return if (!name.isNullOrBlank() &&
            !email.isNullOrBlank() &&
            !imageUrl.isNullOrBlank()
        ) {
            CachedProfileDto(
                name = name,
                email = email,
                imageUrl = imageUrl
            )
        } else {
            null
        }
    }


    /* -------- ONE-TIME READS ---------- */

    suspend fun getAccessToken(): String =
        accessTokenFlow().first()

    suspend fun getRefreshToken(): String =
        refreshTokenFlow().first()



    /* ----------- WRITES --------------- */

    suspend fun saveLoginInfo(login: LoginResponseDto) {
        context.dataStore.edit {
            it[ACCESS_TOKEN] = login.accessToken
            it[REFRESH_TOKEN] = login.refreshToken
            it[EMAIL] = login.customer.email
            it[NAME] = login.customer.name
        }
    }

    suspend fun saveOnBoardingCompleted(completed: Boolean) {
        context.dataStore.edit {
            it[ONBOARDING_COMPLETED] = completed
        }
    }

    suspend fun saveAccessToken(accessToken: String) {
        context.dataStore.edit {
            it[ACCESS_TOKEN] = accessToken
        }
    }

    suspend fun saveProfileData(name:String,email:String,url:String){
        context.dataStore.edit {
            it[NAME] = name
            it[EMAIL] = email
            it[PROFILE_URL] = url
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit {
            it.clear()
        }
    }
}
