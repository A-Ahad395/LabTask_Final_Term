package com.university.studentauthapp

import com.university.studentauthapp.R
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.university.studentauthapp.R.layout

class SplashActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(layout.activity_splash)

        auth = FirebaseAuth.getInstance()

        Handler(Looper.getMainLooper()).postDelayed({

            val currentUser = auth.currentUser

            if (currentUser != null) {

                startActivity(
                    Intent(this, HomeActivity::class.java)
                )

            } else {

                startActivity(
                    Intent(this, LoginActivity::class.java)
                )
            }

            finish()

        }, 2000)
    }
}