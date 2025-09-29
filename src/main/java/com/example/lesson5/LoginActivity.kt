package com.example.lesson5

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.lesson5.databinding.ActivityLoginBinding
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Инициализация binding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // "Forgot Password?"
        binding.tvForgot.setOnClickListener {
            Toast.makeText(this, "Forgot password tapped", Toast.LENGTH_SHORT).show()
        }

        // Кнопка "Log in"
        binding.btnLogin.setOnClickListener {
            val email = textOf(binding.etEmail)
            val pass = textOf(binding.etPassword)

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Введите email и пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: реальная авторизация
            Toast.makeText(this, "Log in: $email", Toast.LENGTH_SHORT).show()
        }
    }

    private fun textOf(et: TextInputEditText): String {
        return et.text?.toString()?.trim().orEmpty()
    }
}
