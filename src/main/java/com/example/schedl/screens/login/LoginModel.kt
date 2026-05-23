package com.example.schedl.screens.login

import com.example.schedl.app.CustomApp

class LoginModel(private val app: CustomApp) {
    fun isValidCredentials(username: String, password: String): Boolean {
        val isValid = app.validateUser(username, password)

        if (isValid) {
            val user = app.getUserByUsername(username)
            user?.let { app.setCurrentUser(it) }
        }

        return isValid
    }
}