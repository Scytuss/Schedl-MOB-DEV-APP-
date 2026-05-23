package com.example.schedl.screens.login

class LoginPresenter(
    private val view: LoginContract.View,
    private val model: LoginModel
) : LoginContract.Presenter {

    override fun onLoginClicked(username: String, password: String) {

        if (username.isEmpty() || password.isEmpty()) {
            view.showMessage("Please fill all fields")
            return
        }

        val isValid = model.isValidCredentials(username, password)

        if (isValid) {
            view.showMessage("Login Successful")
            view.navigateToDashboard()
        } else {
            view.showMessage("Invalid Credentials")
        }
    }

    override fun onRegisterClicked() {
        view.navigateToRegister()
    }
}