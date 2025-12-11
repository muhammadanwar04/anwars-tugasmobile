package com.example.intenttheory2309020053

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class MoveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_move)

        val tvMove = findViewById<TextView>(R.id.tv_move)

        val person = intent.getParcelableExtra<Person>("EXTRA_PERSON")

        if (person != null) {
            val text = "Object diterima:\nNama: ${person.name}\nUmur: ${person.age}\nEmail: ${person.email}"
            tvMove.text = text
            return
        }

        val name = intent.getStringExtra("EXTRA_NAME")
        val age = intent.getIntExtra("EXTRA_AGE", -1)

        if (name != null && age != -1) {
            tvMove.text = "Nama: $name\nUmur: $age"
        } else {
            tvMove.text = getString(R.string.text_default_move)
        }
    }
}