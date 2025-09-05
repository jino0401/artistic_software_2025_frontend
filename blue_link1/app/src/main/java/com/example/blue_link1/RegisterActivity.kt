package com.example.artisticsoftware

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.blue_link1.network.RetrofitClient
import com.example.blue_link1.network.UserData
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val editStudentId = findViewById<EditText>(R.id.editStudentId)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val btnRegisterSubmit = findViewById<Button>(R.id.btnRegisterSubmit)

        btnRegisterSubmit.setOnClickListener {
            val studentId = editStudentId.text.toString()
            val password = editPassword.text.toString()

            if (studentId.isBlank() || password.isBlank()) {
                Toast.makeText(this, "모든 항목을 입력하세요", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val userData = UserData(studentId, password)

            RetrofitClient.apiService.registerUser(userData).enqueue(object : Callback<Void> {
                override fun onResponse(call: Call<Void>, response: Response<Void>) {
                    if (response.isSuccessful) {
                        Toast.makeText(this@RegisterActivity, "회원가입 성공!", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@RegisterActivity, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this@RegisterActivity, "회원가입 실패 (이미 존재할 수 있음)", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<Void>, t: Throwable) {
                    Toast.makeText(this@RegisterActivity, "서버 오류: ${t.message}", Toast.LENGTH_LONG).show()
                }
            })
        }
    }
}
