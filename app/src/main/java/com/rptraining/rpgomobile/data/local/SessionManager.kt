package com.rptraining.rpgomobile.data.local

import android.content.Context

class SessionManager(
    context: Context
) {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            PREFERENCES_NAME,
            Context.MODE_PRIVATE
        )

    fun guardarSesion(correo: String) {
        preferences.edit()
            .putBoolean(KEY_AUTHENTICATED, true)
            .putString(KEY_EMAIL, correo)
            .apply()
    }

    fun haySesionActiva(): Boolean {
        return preferences.getBoolean(
            KEY_AUTHENTICATED,
            false
        )
    }

    fun obtenerCorreo(): String {
        return preferences.getString(
            KEY_EMAIL,
            ""
        ).orEmpty()
    }

    fun cerrarSesion() {
        preferences.edit()
            .remove(KEY_AUTHENTICATED)
            .remove(KEY_EMAIL)
            .apply()
    }

    companion object {
        private const val PREFERENCES_NAME = "rpgo_session"
        private const val KEY_AUTHENTICATED = "authenticated"
        private const val KEY_EMAIL = "email"
    }
}