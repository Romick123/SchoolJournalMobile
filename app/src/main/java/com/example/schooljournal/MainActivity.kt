package com.example.schooljournal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvClass = findViewById<TextView>(R.id.tvClass)

        // "Профиль ученика" — просто захардкоженные данные
        tvName.text = "Ученик: Иванов Иван Иванович"
        tvClass.text = "Класс: 9А"

        findViewById<Button>(R.id.btnSchedule).setOnClickListener {
            startActivity(Intent(this, ScheduleActivity::class.java))
        }

        findViewById<Button>(R.id.btnGrades).setOnClickListener {
            startActivity(Intent(this, GradesActivity::class.java))
        }
    }
}
