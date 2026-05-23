package com.example.schedl.screens.register

interface RegisterContract {

    interface View {
        fun showMessage(message: String)
        fun navigateToLogin()
    }

    interface Presenter {
        fun onRegisterClicked(
            username: String,
            password: String,
            passwordConfirm: String
        )
        fun onLoginClicked()
    }
}