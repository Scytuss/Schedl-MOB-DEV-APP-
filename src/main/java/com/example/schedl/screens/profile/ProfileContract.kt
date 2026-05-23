package com.example.schedl.screens.profile

interface ProfileContract {

    interface View {
        fun showUserData(username: String, fullName: String, email: String, birthday: String)
        fun showMessage(message: String)
        fun navigateToDashboard()
        fun closeEditDialog()
    }

    interface Presenter {
        fun loadUserData()
        fun onEditProfileClicked()
        fun onSaveProfileClicked(fullName: String, email: String, birthday: String)
        fun onBackClicked()
    }
}