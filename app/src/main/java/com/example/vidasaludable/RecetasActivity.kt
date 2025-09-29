package com.example.vidasaludable

import android.content.Intent
import android.os.Bundle
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class RecetasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recetas)

        val itemDesayuno = findViewById<FrameLayout>(R.id.itemDesayuno)
        val itemPostres = findViewById<FrameLayout>(R.id.itemPostres)
        val itemEnsaladas = findViewById<FrameLayout>(R.id.itemEnsaladas)
        val itemAlmuerzo = findViewById<FrameLayout>(R.id.itemAlmuerzo)
        val itemCena = findViewById<FrameLayout>(R.id.itemCena)

        fun openCategory(name: String) {
            val intent = Intent(this, CategoryActivity::class.java)
            intent.putExtra("categoria", name)
            startActivity(intent)
        }

        itemDesayuno.setOnClickListener { openCategory("Desayuno") }
        itemPostres.setOnClickListener { openCategory("Postres") }
        itemEnsaladas.setOnClickListener { openCategory("Ensaladas") }
        itemAlmuerzo.setOnClickListener { openCategory("Almuerzo") }
        itemCena.setOnClickListener { openCategory("Cena") }
    }
}
