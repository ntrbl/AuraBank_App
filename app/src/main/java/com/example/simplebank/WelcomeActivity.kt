package com.example.simplebank

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * Animated Entry Screen.
 * Demonstrates basic View Property Animations (Alpha/Translation).
 */
class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val btnGetStarted: Button = findViewById(R.id.btnGetStarted)
        val imgLogo: ImageView = findViewById(R.id.imgLogo)
        val tvTitle: TextView = findViewById(R.id.tvTitle)

        // Setup Initial State (Hide button to prepare for animation)
        btnGetStarted.alpha = 0f
        btnGetStarted.translationY = 200f // Push it down

        imgLogo.alpha = 0f
        tvTitle.alpha = 0f

        // Execute Animations
        // 1. Fade in logo
        imgLogo.animate().alpha(1f).setDuration(800).start()
        tvTitle.animate().alpha(1f).setDuration(800).setStartDelay(200).start()

        // 2. Slide button up and fade in
        btnGetStarted.animate()
            .alpha(1f)
            .translationY(0f) // Move to original position
            .setDuration(1000)
            .setStartDelay(500) // Wait half a second
            .withEndAction {
                // Add a "Pulse" effect after it appears
                startPulseAnimation(btnGetStarted)
            }
            .start()

        // Navigation Logic
        btnGetStarted.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun startPulseAnimation(view: View) {
        view.animate()
            .scaleX(1.05f)
            .scaleY(1.05f)
            .setDuration(800)
            .withEndAction {
                view.animate().scaleX(1f).scaleY(1f).setDuration(800).withEndAction {
                    startPulseAnimation(view) // Loop
                }.start()
            }.start()
    }
}