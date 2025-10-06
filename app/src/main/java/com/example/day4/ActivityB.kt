package com.example.day4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class ActivityB : AppCompatActivity() {
    companion object {
        const val RESULT_SUCCESS = 1
        const val RESULT_INVALID_EMAIL = 2
        const val RESULT_INVALID_CONTACT = 3
        const val RESULT_VALIDATION_FAILED = 4
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityb)
        LeakManager.leakedActivity = this
        val button: Button = findViewById(R.id.btn2)
        button.setOnClickListener {
            val user = intent.getSerializableExtra("user_data") as User
            Log.d("poshmark", user.contact)
            when {
                user.contact.toCharArray().size != 10 -> {
                    val resultIntent = Intent().apply {
                        putExtra("error", "Invalid contact number")
                    }
                    setResult(RESULT_INVALID_CONTACT, resultIntent)
                }

                !android.util.Patterns.EMAIL_ADDRESS.matcher(user.email).matches() -> {
                    val resultIntent = Intent().apply {
                        putExtra("error", "Invalid email format")
                    }
                    setResult(RESULT_INVALID_EMAIL, resultIntent)
                }

                user.password == "poshmark" -> {
                    val result = Intent().apply {
                        putExtra("result_user", user)
                    }
                    setResult(RESULT_SUCCESS, result)
                }

                else -> {
                    val resultIntent = Intent().apply {
                        putExtra("error", "Validation failed")
                    }
                    setResult(RESULT_VALIDATION_FAILED, resultIntent)
                }
            }

            finish()
        }
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d("MemoryLeak", "Leaked Activity: ${LeakManager.leakedActivity}")
    }

}