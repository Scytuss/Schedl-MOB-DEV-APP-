package com.example.schedl.screens.register

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.schedl.R
import com.example.schedl.app.CustomApp
import com.example.schedl.screens.login.LoginActivity

class RegisterActivity : Activity(), RegisterContract.View {

    private lateinit var presenter: RegisterContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val app = application as CustomApp
        presenter = RegisterPresenter(this, RegisterModel(app))

        val usernameEt = findViewById<EditText>(R.id.editTextUsername)
        val passwordEt = findViewById<EditText>(R.id.editTextPassword)
        val passwordConfirmEt = findViewById<EditText>(R.id.editTextPasswordConfirm)

        val registerBtn = findViewById<Button>(R.id.buttonRegister)
        val loginLink = findViewById<TextView>(R.id.textviewLoginLink)

        registerBtn.setOnClickListener {
            presenter.onRegisterClicked(
                usernameEt.text.toString(),
                passwordEt.text.toString(),
                passwordConfirmEt.text.toString()
            )
        }

        loginLink.setOnClickListener {
            presenter.onLoginClicked()
        }
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}