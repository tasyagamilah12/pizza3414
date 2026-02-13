package com.example.pizza_3414

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnLogin: Button = findViewById(R.id.buttonLogin)
        val txtUsername: TextView = findViewById(R.id.editTextUsername)
        val txtPassword: TextView = findViewById(R.id.editTextPassword)
        //event -> di-klik
        btnLogin.setOnClickListener {
            var user = txtUsername.text.toString().trim()
            var pwd = txtPassword.text.toString().trim()

            if (user.isEmpty()){
                txtUsername.error = "Email required"
                txtUsername.requestFocus()
                return@setOnClickListener
            }
            if (pwd.isEmpty()){
                txtPassword.error = "Password required"
                txtPassword.requestFocus()
                return@setOnClickListener
            }
        }

        }
    }
}