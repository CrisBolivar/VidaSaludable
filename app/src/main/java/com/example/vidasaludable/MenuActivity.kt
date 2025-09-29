
package com.example.vidasaludable

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnEjercicios = findViewById<Button>(R.id.btnEjercicios)
        val btnMeditacion = findViewById<Button>(R.id.btnMeditacion)
        val btnRecetas = findViewById<Button>(R.id.btnRecetas)
        val btnProgreso = findViewById<Button>(R.id.btnProgreso)

        btnEjercicios.setOnClickListener {
            startActivity(Intent(this, EjerciciosActivity::class.java))
        }

        btnMeditacion.setOnClickListener {
            startActivity(Intent(this, MeditacionActivity::class.java))
        }

        btnRecetas.setOnClickListener {
            startActivity(Intent(this, RecetasActivity::class.java))
        }

        btnProgreso.setOnClickListener {
            startActivity(Intent(this, ProgresoActivity::class.java))
        }
    }
}
