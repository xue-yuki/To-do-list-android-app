package com.erlangga.todolist.ui.auth

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.erlangga.todolist.MainActivity
import com.erlangga.todolist.R
import com.erlangga.todolist.databinding.ActivityLoginBinding
import com.erlangga.todolist.utils.SharedPreferencesHelper

class LoginActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefsHelper: SharedPreferencesHelper
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        prefsHelper = SharedPreferencesHelper(this)
        
        setupWindowInsets()
        setupClickListeners()
    }
    
    private fun setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    
    private fun setupClickListeners() {
        // Login button click
        binding.loginButton.setOnClickListener {
            validateAndLogin()
        }
        
        // Sign up text click
        binding.signUpText.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
        
        // Forgot password click
        binding.forgotPasswordText.setOnClickListener {
            Toast.makeText(this, "Forgot Password - Coming Soon", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun validateAndLogin() {
        val email = binding.emailInput.text.toString().trim()
        val password = binding.passwordInput.text.toString().trim()
        val rememberMe = binding.rememberMeCheckbox.isChecked
        
        // Reset errors
        binding.emailInputLayout.error = null
        binding.passwordInputLayout.error = null
        
        var isValid = true
        
        // Validate email
        if (email.isEmpty()) {
            binding.emailInputLayout.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (!isValidEmail(email) && !isValidUsername(email)) {
            binding.emailInputLayout.error = getString(R.string.error_invalid_email)
            isValid = false
        }
        
        // Validate password
        if (password.isEmpty()) {
            binding.passwordInputLayout.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (password.length < 6) {
            binding.passwordInputLayout.error = getString(R.string.error_password_short)
            isValid = false
        }
        
        if (isValid) {
            // Simulate login (in real app, you would authenticate with backend)
            performLogin(email, password, rememberMe)
        }
    }
    
    private fun performLogin(email: String, password: String, rememberMe: Boolean) {
        // Simulate login success
        // In a real app, you would validate credentials with a backend server
        
        // Save user session
        prefsHelper.setLoggedIn(true)
        prefsHelper.setEmail(email)
        prefsHelper.setUsername(email.substringBefore("@"))
        
        // Show success message
        Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show()
        
        // Navigate to MainActivity
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
    
    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    private fun isValidUsername(username: String): Boolean {
        // Username should be at least 3 characters and contain only letters, numbers, and underscores
        return username.length >= 3 && username.matches(Regex("^[a-zA-Z0-9_]+$"))
    }
}
