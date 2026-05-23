package com.example.schedl.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.schedl.R
import com.example.schedl.app.CustomApp
import com.example.schedl.screens.dashboard.DashboardActivity
import com.example.schedl.screens.register.RegisterActivity

class LoginActivity : Activity(), LoginContract.View {

    private lateinit var presenter: LoginContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val app = application as CustomApp
        presenter = LoginPresenter(this, LoginModel(app))

        val registerLink = findViewById<TextView>(R.id.textviewRegisterLink)
        val loginBtn = findViewById<Button>(R.id.buttonLogin)
        val usernameEt = findViewById<EditText>(R.id.editTextUsername)
        val passwordEt = findViewById<EditText>(R.id.editTextPassword)

        registerLink.setOnClickListener {
            presenter.onRegisterClicked()
        }

        loginBtn.setOnClickListener {
            val username = usernameEt.text.toString()
            val password = passwordEt.text.toString()
            presenter.onLoginClicked(username, password)
        }
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToDashboard() {
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }

    override fun navigateToRegister() {
        startActivity(Intent(this, RegisterActivity::class.java))
    }
}