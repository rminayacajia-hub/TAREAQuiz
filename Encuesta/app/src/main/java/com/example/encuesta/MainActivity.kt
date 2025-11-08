package com.example.encuesta

import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var rg = findViewById<RadioGroup>(R.id.rg_pregunta)
        var resumen ="No seleccionado"
        var btnEnviar= findViewById<Button>(R.id.btn_enviar)

        rg.setOnCheckedChangeListener { group, checkedId ->
            resumen = when (checkedId) {
                R.id.rb_excelente -> "Excelente"
                R.id.rb_bueno -> "Bueno"
                R.id.rb_regular -> "Regular"
                R.id.rb_malo -> "Malo"
                else -> "No seleccionado"
            }

        }

        btnEnviar.setOnClickListener {
            Toast.makeText(this, "Su nivel de Satisfación es $resumen", Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}