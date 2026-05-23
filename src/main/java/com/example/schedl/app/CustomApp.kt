package com.example.schedl.app

import android.app.Application
import android.util.Log
import com.example.schedl.data.User

class CustomApp : Application() {

    private val users = mutableListOf<User>()
    private var currentUser: User? = null

    override fun onCreate() {
        super.onCreate()
        Log.d("Schedl", "Application onCreate called")

        // Add default admin user for testing
        users.add(User("Admin", "12345678"))
        currentUser = users[0]
    }

    fun getCurrentUser(): User? = currentUser

    fun setCurrentUser(user: User) {
        currentUser = user
        Log.d("Schedl", "Current user set to: ${user.username}")
    }

    fun getUser(): User? = currentUser

    fun registerUser(newUser: User): Boolean {
        if (isUserExists(newUser.username)) {
            Log.w("Schedl", "Registration failed: Username '${newUser.username}' already exists")
            return false
        }
        users.add(newUser)
        Log.d("Schedl", "User registered successfully: ${newUser.username}")
        return true
    }

    fun isUserExists(username: String): Boolean {
        return users.any { it.username.equals(username, ignoreCase = true) }
    }

    fun validateUser(username: String, password: String): Boolean {
        val user = users.find {
            it.username.equals(username, ignoreCase = true) && it.password == password
        }
        return user != null
    }


    fun getUserByUsername(username: String): User? {
        return users.find { it.username.equals(username, ignoreCase = true) }
    }

    fun updateUser(oldUsername: String, updatedUser: User): Boolean {
        val index = users.indexOfFirst { it.username.equals(oldUsername, ignoreCase = true) }
        if (index != -1) {
            users[index] = updatedUser
            // If the updated user is the current user, update currentUser as well
            if (currentUser?.username.equals(oldUsername, ignoreCase = true)) {
                currentUser = updatedUser
                Log.d("Schedl", "Current user updated from '$oldUsername' to '${updatedUser.username}'")
            }
            Log.d("Schedl", "User updated successfully: $oldUsername -> ${updatedUser.username}")
            return true
        }
        Log.w("Schedl", "Update failed: User '$oldUsername' not found")
        return false
    }

    fun getAllUsers(): List<User> = users.toList()

    fun clearCurrentUser() {
        currentUser = null
        Log.d("Schedl", "Current user cleared")
    }
}