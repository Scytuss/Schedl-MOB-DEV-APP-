package com.example.schedl.screens.register

class RegisterPresenter(
    private val view: RegisterContract.View,
    private val model: RegisterModel
) : RegisterContract.Presenter {

    override fun onRegisterClicked(
        username: String,
        password: String,
        passwordConfirm: String
    ) {
        // Check for empty fields
        if (username.isEmpty() || password.isEmpty() || passwordConfirm.isEmpty()) {
            view.showMessage("Please fill all fields")
            return
        }

        // Check password length
        if (password.length < 8) {
            view.showMessage("Password must be at least 8 characters")
            return
        }

        // Check if passwords match
        if (password != passwordConfirm) {
            view.showMessage("Passwords do not match")
            return
        }

        // Attempt to register user
        val success = model.registerUser(username, password)

        if (success) {
            view.showMessage("Registration Successful!")
            view.navigateToLogin()
        } else {
            view.showMessage("Username already exists. Please choose another one.")
        }
    }

    override fun onLoginClicked() {
        view.navigateToLogin()
    }
}