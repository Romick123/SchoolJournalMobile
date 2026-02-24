package com.example.schooljournal

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GradesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grades)

        val gradesText = """
            Математика: 5, 4, 5
            Русский язык: 4, 4, 5
            История: 5, 5
            Физика: 4, 3, 4
            Английский язык: 5, 5, 5
        """.trimIndent()

        findViewById<TextView>(R.id.tvGrades).text = gradesText
    }
}