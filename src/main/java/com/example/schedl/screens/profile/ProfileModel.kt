package com.example.schedl.screens.profile

import com.example.schedl.app.CustomApp
import com.example.schedl.data.User

class ProfileModel(private val app: CustomApp) {

    fun getCurrentUser(): User? {
        return app.getCurrentUser()
    }

    fun updateUserProfile(fullName: String, email: String, birthday: String): Boolean {
        val currentUser = app.getCurrentUser()
        if (currentUser != null) {
            currentUser.fullName = fullName
            currentUser.email = email
            currentUser.birthday = birthday
            return true
        }
        return false
    }
}