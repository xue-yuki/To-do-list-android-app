package com.erlangga.todolist.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.erlangga.todolist.MainActivity
import com.erlangga.todolist.R
import com.erlangga.todolist.databinding.ActivitySplashBinding
import com.erlangga.todolist.ui.auth.LoginActivity
import com.erlangga.todolist.utils.SharedPreferencesHelper

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private lateinit var prefsHelper: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Enable edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        prefsHelper = SharedPreferencesHelper(this)

        // Start animations
        startAnimations()

        // Navigate after delay
        navigateToNextScreen()
    }

    private fun startAnimations() {
        // Logo animation - scale in with fade
        val logoAnimation = AnimationUtils.loadAnimation(this, R.anim.scale_in)
        binding.logoContainer.startAnimation(logoAnimation)

        // Tagline animation - fade in with delay
        Handler(Looper.getMainLooper()).postDelayed({
            val taglineAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            binding.taglineText.startAnimation(taglineAnimation)
        }, 300)

        // Loading indicator animation - slide up with delay
        Handler(Looper.getMainLooper()).postDelayed({
            val loadingAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_up)
            binding.loadingProgressBar.startAnimation(loadingAnimation)
            binding.loadingText.startAnimation(loadingAnimation)
        }, 600)
    }

    private fun navigateToNextScreen() {
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = if (prefsHelper.isLoggedIn()) {
                // User sudah login, redirect ke Home
                Intent(this, MainActivity::class.java)
            } else {
                // User belum login, redirect ke Login
                Intent(this, LoginActivity::class.java)
            }

            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 2500) // 2.5 detik delay
    }
}
