package com.example.schooljournal
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScheduleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_schedule)

        val scheduleText = """
            Понедельник:
            1. Математика
            2. Русский язык
            3. История
            
            Вторник:
            1. Физика
            2. Литература
            3. Английский язык
            
            Среда:
            1. Химия
            2. Биология
            3. География
        """.trimIndent()

        findViewById<TextView>(R.id.tvSchedule).text = scheduleText
    }
}