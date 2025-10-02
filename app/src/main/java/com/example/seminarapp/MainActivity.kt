package com.example.seminarapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputName = findViewById<EditText>(R.id.inputName)
        val inputEmail = findViewById<EditText>(R.id.inputEmail)
        val rememberMe = findViewById<CheckBox>(R.id.rememberMe)
        val buttonSubmit = findViewById<Button>(R.id.buttonSubmit)

        val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
        inputName.setText(sharedPref.getString("NAME", ""))
        inputEmail.setText(sharedPref.getString("EMAIL", ""))
        rememberMe.isChecked = sharedPref.getBoolean("REMEMBER_ME", false)

        buttonSubmit.setOnClickListener {
            val editor = sharedPref.edit()
            if (rememberMe.isChecked) {
                editor.putString("NAME", inputName.text.toString())
                editor.putString("EMAIL", inputEmail.text.toString())
                editor.putBoolean("REMEMBER_ME", true)
            } else {
                editor.clear()
            }
            editor.apply()

            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("EXTRA_NAME", inputName.text.toString())
                putExtra("EXTRA_EMAIL", inputEmail.text.toString())
            }
            startActivity(intent)
        }
    }
}
