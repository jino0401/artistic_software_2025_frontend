package com.example.blue_link1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AttendanceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sid = intent.getStringExtra("student_id") ?: "Unknown"
        val tv = TextView(this).apply {
            text = "출석 관리 화면\n학번: $sid\n(여기에 비콘/로그/기록 연동 예정)"
            textSize = 18f
            setPadding(32, 100, 32, 32)
        }
        setContentView(tv)
    }
}
