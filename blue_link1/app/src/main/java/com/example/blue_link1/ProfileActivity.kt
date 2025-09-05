package com.example.blue_link1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sid = intent.getStringExtra("student_id") ?: "Unknown"
        val tv = TextView(this).apply {
            text = "프로필 화면\n학번: $sid\n(서버에서 사용자 정보 가져와 표시 예정)"
            textSize = 18f
            setPadding(32, 100, 32, 32)
        }
        setContentView(tv)
    }
}
