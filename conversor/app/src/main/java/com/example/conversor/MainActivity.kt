package com.example.conversor

import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var rg_unidades = findViewById<RadioGroup>(R.id.rg_unidades)

        rg_unidades.setOnCheckedChangeListener { group, checkedId ->
            val txt_valor = findViewById<TextView>(R.id.txt_valor)
            var valor = txt_valor.text.toString().toDouble()
            var lbl_resultado = findViewById<TextView>(R.id.lbl_resultado)
            lbl_resultado.text = when (checkedId) {
                R.id.rb_longitud -> "Longitud: $valor km"
                R.id.rb_temperatura -> "Temperatura: $valor °C"
                R.id.rb_peso -> "Peso: $valor kg"
                else -> "Resultado: $valor"
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}