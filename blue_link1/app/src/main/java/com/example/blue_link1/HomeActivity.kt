package com.example.blue_link1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnAttendance = findViewById<Button>(R.id.btnAttendance)
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        val btnSettings = findViewById<Button>(R.id.btnSettings)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // LoginActivity에서 전달한 학번 표시
        val studentId = intent.getStringExtra("student_id") ?: "Unknown"
        tvWelcome.text = "환영합니다! 학번: $studentId"

        btnAttendance.setOnClickListener {
            val i = Intent(this, AttendanceActivity::class.java)
            i.putExtra("student_id", studentId)
            startActivity(i)
        }

        btnProfile.setOnClickListener {
            val i = Intent(this, ProfileActivity::class.java)
            i.putExtra("student_id", studentId)
            startActivity(i)
        }

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(i)
            finish()
        }
    }
}
