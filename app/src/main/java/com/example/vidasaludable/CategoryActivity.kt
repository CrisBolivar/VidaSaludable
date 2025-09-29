package com.example.vidasaludable

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ExpandableListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.SimpleExpandableListAdapter

class CategoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        val titleView = findViewById<TextView>(R.id.tvCategoryTitle)
        val expandableListView = findViewById<ExpandableListView>(R.id.expandableListView)

        val categoria = intent.getStringExtra("categoria") ?: "Recetas"
        titleView.text = categoria

        // Definir los listados según la categoría
        val queComer = when (categoria) {
            "Desayuno" -> listOf("Pancakes", "Huevos", "Sándwich")
            "Postres" -> listOf("Frutas", "Chocolate", "Yogurt")
            "Ensaladas" -> listOf("Ensalada roja", "Ensalada César", "Ensaladilla rusa")
            "Almuerzo" -> listOf("Pescados", "Carnes", "Granos")
            "Cena" -> listOf("Verdura", "Pasta", "Granos")
            else -> listOf("Item 1", "Item 2", "Item 3")
        }

        // Ejemplo de enlaces (puedes cambiarlos por enlaces reales)
        val enlaces = when (categoria) {
            "Desayuno" -> listOf(
                "https://www.youtube.com/results?search_query=receta+pancakes",
                "https://www.youtube.com/results?search_query=receta+huevos",
                "https://www.youtube.com/results?search_query=receta+sandwich"
            )
            "Postres" -> listOf(
                "https://www.youtube.com/results?search_query=receta+postres+frutas",
                "https://www.youtube.com/results?search_query=receta+chocolate",
                "https://www.youtube.com/results?search_query=receta+yogurt"
            )
            "Ensaladas" -> listOf(
                "https://www.youtube.com/results?search_query=ensalada+roja",
                "https://www.youtube.com/results?search_query=ensalada+cesar",
                "https://www.youtube.com/results?search_query=ensaladilla+rusa"
            )
            "Almuerzo" -> listOf(
                "https://www.youtube.com/results?search_query=receta+pescados",
                "https://www.youtube.com/results?search_query=receta+carnes",
                "https://www.youtube.com/results?search_query=receta+granos"
            )
            "Cena" -> listOf(
                "https://www.youtube.com/results?search_query=receta+verduras",
                "https://www.youtube.com/results?search_query=receta+pasta",
                "https://www.youtube.com/results?search_query=receta+granos"
            )
            else -> listOf(
                "https://www.youtube.com"
            )
        }

        // Preparar estructura para SimpleExpandableListAdapter
        val groupList = ArrayList<Map<String, String>>()
        val childList = ArrayList<List<Map<String, String>>>()

        // Grupo 1
        val g1 = HashMap<String, String>()
        g1["GROUP_NAME"] = "¿Qué quieres comer?"
        groupList.add(g1)

        val childrenG1 = ArrayList<Map<String, String>>()
        for (item in queComer) {
            val m = HashMap<String, String>()
            m["CHILD_NAME"] = item
            childrenG1.add(m)
        }
        childList.add(childrenG1)

        // Grupo 2
        val g2 = HashMap<String, String>()
        g2["GROUP_NAME"] = "Recetas fáciles"
        groupList.add(g2)

        val childrenG2 = ArrayList<Map<String, String>>()
        for (link in enlaces) {
            val m = HashMap<String, String>()
            // mostramos una etiqueta amigable como texto del enlace
            m["CHILD_NAME"] = "Ver receta en YouTube"
            // guardamos la URL como valor extra concatenado (no necesario para el adapter)
            m["URL"] = link
            childrenG2.add(m)
        }
        childList.add(childrenG2)

        // adapter
        val groupFrom = arrayOf("GROUP_NAME")
        val groupTo = intArrayOf(android.R.id.text1)
        val childFrom = arrayOf("CHILD_NAME")
        val childTo = intArrayOf(android.R.id.text1)

        val adapter = SimpleExpandableListAdapter(
            this,
            groupList,
            android.R.layout.simple_expandable_list_item_1,
            groupFrom,
            groupTo,
            childList,
            android.R.layout.simple_list_item_1,
            childFrom,
            childTo
        )

        expandableListView.setAdapter(adapter)

        // click en elementos
        expandableListView.setOnChildClickListener { parent, v, groupPosition, childPosition, id ->
            if (groupPosition == 0) {
                // "¿Qué quieres comer?" -> mostrar Toast o pantalla con detalle
                val elegido = queComer[childPosition]
                Toast.makeText(this, "Elegiste: $elegido", Toast.LENGTH_SHORT).show()
            } else if (groupPosition == 1) {
                // "Recetas fáciles" -> abrir enlace
                val url = enlaces[childPosition]
                val i = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                startActivity(i)
            }
            true
        }
    }
}
