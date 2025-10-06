package com.example.day4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.MutableLiveData
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var getResult: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        getResult =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                Log.d("Poshmark", result.resultCode.toString())
                when (result.resultCode) {
                    ActivityB.RESULT_SUCCESS -> {
                        val user = result.data?.getSerializableExtra("result_user") as User
                        Toast.makeText(this, "Login Success for ${user.name}", Toast.LENGTH_SHORT)
                            .show()
                    }

                    ActivityB.RESULT_INVALID_EMAIL -> {
                        val error = result.data?.getStringExtra("error")
                        Toast.makeText(this, "Error - $error", Toast.LENGTH_SHORT).show()
                    }

                    ActivityB.RESULT_VALIDATION_FAILED -> {
                        val error = result.data?.getStringExtra("error")
                        Toast.makeText(this, "Error - $error", Toast.LENGTH_SHORT).show()
                    }

                    else -> {
                        Toast.makeText(this, "Error - Invalid Phone number", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            }

        val button: Button = findViewById(R.id.submitBtn)
        val inputName = findViewById<TextInputEditText>(R.id.inputName)
        val inputContact = findViewById<TextInputEditText>(R.id.inputContact)
        val inputEmail = findViewById<TextInputEditText>(R.id.inputEmail)
        val inputPassword = findViewById<TextInputEditText>(R.id.inputPassword)

        button.isEnabled = false

        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val name = inputName.text.toString().trim()
                val contact = inputContact.text.toString().trim()
                val email = inputEmail.text.toString().trim()
                val password = inputPassword.text.toString().trim()

                button.isEnabled = name.isNotEmpty() &&
                        contact.isNotEmpty() &&
                        email.isNotEmpty() &&
                        password.isNotEmpty()
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        inputName.addTextChangedListener(watcher)
        inputContact.addTextChangedListener(watcher)
        inputEmail.addTextChangedListener(watcher)
        inputPassword.addTextChangedListener(watcher)
        button.setOnClickListener() {
            val name: String = inputName.text.toString().trim()
            val contact: String = inputContact.text.toString().trim()
            val email: String = inputEmail.text.toString().trim()
            val password: String = inputPassword.text.toString().trim()

            val intent = Intent(this, ActivityB::class.java)
            intent.putExtra("user_data", User(name, email, contact, password))
            getResult.launch(intent)
        }

    }

    override fun onResume() {
        super.onResume()
        LeakManager.leakedActivity?.finish()
        Log.d("MemoryLeak", "Leaked Activity: ${LeakManager.leakedActivity}")
    }
}