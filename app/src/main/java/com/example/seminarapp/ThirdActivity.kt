package com.example.seminarapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.seminarapp.data.AppDb
import com.example.seminarapp.data.Participant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ThirdActivity : AppCompatActivity() {

    private lateinit var db: AppDb
    private lateinit var adapter: ParticipantAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val tvTotal: TextView = findViewById(R.id.textTotal)
        val rvParticipants: RecyclerView = findViewById(R.id.recyclerParticipants)
        val btnFinish: Button = findViewById(R.id.buttonFinish)

        db = AppDb.getInstance(this)

        // set RecyclerView layout manager dulu
        rvParticipants.layoutManager = LinearLayoutManager(this)

        // Ambil data dari Room di background, lalu update UI
        lifecycleScope.launch {
            val participants: List<Participant> = withContext(Dispatchers.IO) {
                db.participantDao().getAllParticipants()
            }

            // update UI di main thread (lifecycleScope default main thread)
            tvTotal.text = "Total peserta: ${participants.size}"
            adapter = ParticipantAdapter(participants)
            rvParticipants.adapter = adapter
        }

        // tombol kembali ke MainActivity (tanpa keluar aplikasi)
        btnFinish.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
        }
    }
}
