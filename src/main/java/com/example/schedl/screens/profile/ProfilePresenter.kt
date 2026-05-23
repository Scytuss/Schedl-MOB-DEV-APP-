package com.example.schedl.screens.profile

class ProfilePresenter(
    private val view: ProfileContract.View,
    private val model: ProfileModel
) : ProfileContract.Presenter {

    override fun loadUserData() {
        val user = model.getCurrentUser()
        if (user != null) {
            view.showUserData(
                user.username,
                user.fullName.ifEmpty { "Not set" },
                user.email.ifEmpty { "Not set" },
                user.birthday.ifEmpty { "Not set" }
            )
        } else {
            view.showMessage("No user logged in")
        }
    }

    override fun onEditProfileClicked() {
        // This will trigger the edit dialog in the Activity
        val user = model.getCurrentUser()
        if (user != null) {
            // Activity will handle showing the dialog with current data
        } else {
            view.showMessage("No user logged in")
        }
    }

    override fun onSaveProfileClicked(fullName: String, email: String, birthday: String) {
        if (fullName.isEmpty() && email.isEmpty() && birthday.isEmpty()) {
            view.showMessage("Please enter at least one field to update")
            return
        }

        val success = model.updateUserProfile(fullName, email, birthday)
        if (success) {
            view.showMessage("Profile updated successfully!")
            view.closeEditDialog()
            loadUserData() // Refresh the displayed data
        } else {
            view.showMessage("Failed to update profile")
        }
    }

    override fun onBackClicked() {
        view.navigateToDashboard()
    }
}