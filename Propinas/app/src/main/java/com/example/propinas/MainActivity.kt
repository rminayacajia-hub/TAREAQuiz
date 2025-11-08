package com.example.propinas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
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

        var btn_calcular = findViewById<Button>(R.id.btn_calcular)
        btn_calcular.setOnClickListener {
            var txt_valor = findViewById<EditText>(R.id.txt_valor)
            var valor = txt_valor.text.toString().toDouble()
            var rb_10xciento = findViewById<RadioButton>(R.id.rb_10xciento)
            var rb_15xciento = findViewById<RadioButton>(R.id.rb_15xciento)
            var rb_20xciento = findViewById<RadioButton>(R.id.rb_20xciento)
            var porcentajeporpina=0.0;
            if (rb_10xciento.isChecked){
                porcentajeporpina=0.10
            }
            if (rb_15xciento.isChecked){
                porcentajeporpina=0.15
            }
            if (rb_20xciento.isChecked){
                porcentajeporpina=0.20
            }
            var total=valor+(valor*porcentajeporpina)
            var propina =(valor*porcentajeporpina)
            var txt_valor_total = findViewById<TextView>(R.id.lbl_valor_total)
            txt_valor_total.setText("Valor Total: "+total.toString())

            var txt_valor_propina = findViewById<TextView>(R.id.lbl_propina)
            txt_valor_propina.setText("Propina: "+propina.toString())


        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}