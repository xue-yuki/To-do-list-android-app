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
import com.erlangga.todolist.databinding.ActivityRegisterBinding
import com.erlangga.todolist.utils.SharedPreferencesHelper

class RegisterActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var prefsHelper: SharedPreferencesHelper
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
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
        // Register button click
        binding.registerButton.setOnClickListener {
            validateAndRegister()
        }
        
        // Sign in text click
        binding.signInText.setOnClickListener {
            finish() // Go back to login
        }
    }
    
    private fun validateAndRegister() {
        val fullName = binding.fullNameInput.text.toString().trim()
        val email = binding.emailInput.text.toString().trim()
        val username = binding.usernameInput.text.toString().trim()
        val password = binding.passwordInput.text.toString().trim()
        val confirmPassword = binding.confirmPasswordInput.text.toString().trim()
        
        // Reset errors
        binding.fullNameInputLayout.error = null
        binding.emailInputLayout.error = null
        binding.usernameInputLayout.error = null
        binding.passwordInputLayout.error = null
        binding.confirmPasswordInputLayout.error = null
        
        var isValid = true
        
        // Validate full name
        if (fullName.isEmpty()) {
            binding.fullNameInputLayout.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (fullName.length < 3) {
            binding.fullNameInputLayout.error = "Name must be at least 3 characters"
            isValid = false
        }
        
        // Validate email
        if (email.isEmpty()) {
            binding.emailInputLayout.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (!isValidEmail(email)) {
            binding.emailInputLayout.error = getString(R.string.error_invalid_email)
            isValid = false
        }
        
        // Validate username
        if (username.isEmpty()) {
            binding.usernameInputLayout.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (username.length < 3) {
            binding.usernameInputLayout.error = "Username must be at least 3 characters"
            isValid = false
        } else if (!isValidUsername(username)) {
            binding.usernameInputLayout.error = "Username can only contain letters, numbers, and underscores"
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
        
        // Validate confirm password
        if (confirmPassword.isEmpty()) {
            binding.confirmPasswordInputLayout.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (password != confirmPassword) {
            binding.confirmPasswordInputLayout.error = getString(R.string.error_password_mismatch)
            isValid = false
        }
        
        if (isValid) {
            // Perform registration
            performRegister(fullName, email, username, password)
        }
    }
    
    private fun performRegister(fullName: String, email: String, username: String, password: String) {
        // Simulate registration success
        // In a real app, you would register user with a backend server
        
        // Save user data
        prefsHelper.setLoggedIn(true)
        prefsHelper.setEmail(email)
        prefsHelper.setUsername(username)
        
        // Show success message
        Toast.makeText(this, getString(R.string.register_success), Toast.LENGTH_SHORT).show()
        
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
        // Username should contain only letters, numbers, and underscores
        return username.matches(Regex("^[a-zA-Z0-9_]+$"))
    }
}

