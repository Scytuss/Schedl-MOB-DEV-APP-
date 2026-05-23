package com.example.schedl.screens.profile

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import com.example.schedl.R
import com.example.schedl.app.CustomApp
import com.example.schedl.screens.dashboard.DashboardActivity

class ProfileActivity : Activity(), ProfileContract.View {

    private lateinit var presenter: ProfileContract.Presenter
    private lateinit var usernameText: TextView
    private lateinit var nameText: TextView
    private lateinit var emailText: TextView
    private lateinit var birthdayText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val app = application as CustomApp
        presenter = ProfilePresenter(this, ProfileModel(app))

        usernameText = findViewById(R.id.textviewUsername)
        nameText = findViewById(R.id.textviewName)
        emailText = findViewById(R.id.textviewEmail)
        birthdayText = findViewById(R.id.textviewBirthday)

        val backButton = findViewById<ImageButton>(R.id.backButton)
        val editButton = findViewById<Button>(R.id.buttonEditProfile)
        val backToDashboardButton = findViewById<Button>(R.id.buttonBack)

        backButton.setOnClickListener {
            presenter.onBackClicked()
        }

        editButton.setOnClickListener {
            presenter.onEditProfileClicked()
            showEditProfileDialog()
        }

        backToDashboardButton.setOnClickListener {
            presenter.onBackClicked()
        }

        presenter.loadUserData()
    }

    private fun showEditProfileDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_edit_profile, null)

        val nameInput = dialogView.findViewById<EditText>(R.id.editTextName)
        val emailInput = dialogView.findViewById<EditText>(R.id.editTextEmail)
        val birthdayInput = dialogView.findViewById<EditText>(R.id.editTextBirthday)

        // Pre-fill with current data
        nameInput.setText(nameText.text.toString().takeIf { it != "Not set" } ?: "")
        emailInput.setText(emailText.text.toString().takeIf { it != "Not set" } ?: "")
        birthdayInput.setText(birthdayText.text.toString().takeIf { it != "Not set" } ?: "")

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                presenter.onSaveProfileClicked(
                    nameInput.text.toString(),
                    emailInput.text.toString(),
                    birthdayInput.text.toString()
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun showUserData(username: String, fullName: String, email: String, birthday: String) {
        usernameText.text = username
        nameText.text = fullName
        emailText.text = email
        birthdayText.text = birthday
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToDashboard() {
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }

    override fun closeEditDialog() {
        // Dialog is already closed by the positive button
    }
}