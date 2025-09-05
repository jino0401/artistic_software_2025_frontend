package com.example.blue_link1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tv = TextView(this).apply {
            text = "설정 화면\n(알림, 로그아웃, 서버 주소 스위치 등 예정)"
            textSize = 18f
            setPadding(32, 100, 32, 32)
        }
        setContentView(tv)
    }
}
