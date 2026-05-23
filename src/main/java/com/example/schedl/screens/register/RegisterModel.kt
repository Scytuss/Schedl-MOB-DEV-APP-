package com.example.schedl.screens.register

import com.example.schedl.app.CustomApp
import com.example.schedl.data.User

class RegisterModel(private val app: CustomApp) {

    fun registerUser(username: String, password: String): Boolean {
        if (app.isUserExists(username)) {
            return false
        }

        val newUser = User(username, password)
        app.registerUser(newUser)
        return true
    }
}