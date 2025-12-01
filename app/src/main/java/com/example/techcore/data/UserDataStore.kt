package com.example.techcore.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class User(
    val name: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val commune: String,
    val houseOrApartment: String,
    val street: String,
    val password: String // Needed internally for saving
)

class UserDataStore(private val context: Context) {

    companion object {
        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("user_prefs")

        val USER_NAME_KEY = stringPreferencesKey("user_name")
        val USER_LAST_NAME_KEY = stringPreferencesKey("user_last_name")
        val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        val USER_PASSWORD_KEY = stringPreferencesKey("user_password")
        val USER_PHONE_KEY = stringPreferencesKey("user_phone")
        val USER_COMMUNE_KEY = stringPreferencesKey("user_commune")
        val USER_HOUSE_OR_APARTMENT_KEY = stringPreferencesKey("user_house_or_apartment")
        val USER_STREET_KEY = stringPreferencesKey("user_street")
    }

    suspend fun saveUser(
        name: String,
        lastName: String,
        email: String,
        password: String,
        phone: String,
        commune: String,
        houseOrApartment: String,
        street: String
    ) {
        context.dataStore.edit {
            it[USER_NAME_KEY] = name
            it[USER_LAST_NAME_KEY] = lastName
            it[USER_EMAIL_KEY] = email
            it[USER_PASSWORD_KEY] = password
            it[USER_PHONE_KEY] = phone
            it[USER_COMMUNE_KEY] = commune
            it[USER_HOUSE_OR_APARTMENT_KEY] = houseOrApartment
            it[USER_STREET_KEY] = street
        }
    }

    val user: Flow<User> = context.dataStore.data.map {
        User(
            name = it[USER_NAME_KEY] ?: "",
            lastName = it[USER_LAST_NAME_KEY] ?: "",
            email = it[USER_EMAIL_KEY] ?: "",
            phone = it[USER_PHONE_KEY] ?: "",
            commune = it[USER_COMMUNE_KEY] ?: "",
            houseOrApartment = it[USER_HOUSE_OR_APARTMENT_KEY] ?: "",
            street = it[USER_STREET_KEY] ?: "",
            password = it[USER_PASSWORD_KEY] ?: ""
        )
    }

    val userEmail = context.dataStore.data.map {
        it[USER_EMAIL_KEY] ?: ""
    }

    val userPassword = context.dataStore.data.map {
        it[USER_PASSWORD_KEY] ?: ""
    }
}