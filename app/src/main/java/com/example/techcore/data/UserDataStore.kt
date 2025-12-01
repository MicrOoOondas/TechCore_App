package com.example.techcore.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

// QUÉ ES: Una clase que gestiona el guardado y la lectura de datos del usuario.
// PARA QUÉ SIRVE: Para guardar la información del usuario de forma persistente en el dispositivo utilizando DataStore, que es la forma moderna y segura de hacerlo.
class UserDataStore(private val context: Context) {

    // QUÉ ES: Un objeto que contiene elementos estáticos de la clase.
    // PARA QUÉ SIRVE: Permite crear una única instancia de DataStore y definir las claves que se usarán para guardar los datos.
    companion object {
        // QUÉ ES: La instancia de DataStore.
        // PARA QUÉ SIRVE: Es el objeto principal que maneja el archivo de preferencias. Se crea una sola vez para toda la aplicación.
        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("user_prefs")

        // QUÉ ES: Claves para cada dato del usuario que queremos guardar.
        // PARA QUÉ SIRVEN: Son como las "etiquetas" que usamos para guardar y recuperar cada pieza de información (nombre, email, etc.).
        val USER_NAME_KEY = stringPreferencesKey("user_name")
        val USER_LAST_NAME_KEY = stringPreferencesKey("user_last_name")
        val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        val USER_PASSWORD_KEY = stringPreferencesKey("user_password")
        val USER_PHONE_KEY = stringPreferencesKey("user_phone")
        val USER_COMMUNE_KEY = stringPreferencesKey("user_commune")
        val USER_HOUSE_OR_APARTMENT_KEY = stringPreferencesKey("user_house_or_apartment")
        val USER_STREET_KEY = stringPreferencesKey("user_street")
    }

    // QUÉ ES: Una función para guardar todos los datos del usuario.
    // PARA QUÉ SIRVE: Recibe todos los datos del formulario de registro y los guarda en el DataStore, cada uno con su clave correspondiente.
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

    // QUÉ ES: Un flujo de datos que expone el email del usuario guardado.
    // PARA QUÉ SIRVE: Permite a otras partes de la app (como la pantalla de login) observar y obtener el email guardado de forma reactiva.
    val userEmail = context.dataStore.data.map {
        it[USER_EMAIL_KEY] ?: "" // Si no hay email guardado, devuelve una cadena vacía.
    }

    // QUÉ ES: Un flujo de datos que expone la contraseña del usuario guardada.
    // PARA QUÉ SIRVE: Permite a la pantalla de login observar y obtener la contraseña guardada para verificarla.
    val userPassword = context.dataStore.data.map {
        it[USER_PASSWORD_KEY] ?: "" // Si no hay contraseña guardada, devuelve una cadena vacía.
    }
}