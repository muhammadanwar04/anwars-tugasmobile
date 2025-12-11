package com.example.intenttheory2309020053

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMove = findViewById<Button>(R.id.btn_move_activity)
        val btnMoveWithData = findViewById<Button>(R.id.btn_move_activity_data)
        val btnMoveObject = findViewById<Button>(R.id.btn_move_activity_object)

        // 1) pindah biasa
        btnMove.setOnClickListener {
            val i = Intent(this@MainActivity, MoveActivity::class.java)
            startActivity(i)
        }

        // 2) pindah sambil mengirim data primitif
        btnMoveWithData.setOnClickListener {
            val i = Intent(this@MainActivity, MoveActivity::class.java)
            i.putExtra("EXTRA_NAME", "Muhammad Anwar")
            i.putExtra("EXTRA_AGE", 19)
            startActivity(i)
        }

        // 3) pindah sambil mengirim object Parcelable
        btnMoveObject.setOnClickListener {
            val person = Person(
                name = "Anwar",
                age = 19,
                email = "anwar@example.com"
            )
            val i = Intent(this@MainActivity, MoveActivity::class.java)
            i.putExtra("EXTRA_PERSON", person)
            startActivity(i)
        }
    }
}