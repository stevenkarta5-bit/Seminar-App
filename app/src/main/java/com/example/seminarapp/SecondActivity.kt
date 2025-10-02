package com.example.seminarapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.seminarapp.data.AppDb
import com.example.seminarapp.data.Participant
import com.example.seminarapp.utils.PrefHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textProfile = findViewById<TextView>(R.id.textProfile)
        val buttonNext = findViewById<Button>(R.id.buttonNext)

        val prefs = PrefHelper(this)
        val name = intent.getStringExtra("NAME") ?: prefs.getName().orEmpty()
        val email = intent.getStringExtra("EMAIL") ?: prefs.getEmail().orEmpty()

        textProfile.text = "Nama: $name\nEmail: $email"

        // Insert ke Room (jika belum ada)
        val db = AppDb.getInstance(this)
        CoroutineScope(Dispatchers.IO).launch {
            val dao = db.participantDao()
            val existing = dao.findParticipant(name, email)
            if (existing == null) {
                dao.insert(Participant(name = name, email = email, checkedIn = true))
            }
        }

        buttonNext.setOnClickListener {
            val intent = Intent(this, ThirdActivity::class.java)
            startActivity(intent)
        }
    }
}
