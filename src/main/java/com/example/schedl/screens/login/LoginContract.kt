package com.example.schedl.screens.login

interface LoginContract {

    interface View {
        fun showMessage(message: String)
        fun navigateToDashboard()
        fun navigateToRegister()
    }

    interface Presenter {
        fun onLoginClicked(username: String, password: String)
        fun onRegisterClicked()
    }
}