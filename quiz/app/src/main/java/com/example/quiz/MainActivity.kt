package com.example.quiz

import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    var p1_correcta = 0
    var p2_correcta = 0
    var p3_correcta = 0
    var p4_correcta = 0
    var p5_correcta = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var rg_p1= findViewById<RadioGroup>(R.id.rg_pregunta1)
        var rg_p2= findViewById<RadioGroup>(R.id.rg_pregunta2)
        var rg_p3= findViewById<RadioGroup>(R.id.rg_pregunta3)
        var rg_p4= findViewById<RadioGroup>(R.id.rg_pregunta4)
        var rg_p5= findViewById<RadioGroup>(R.id.rg_pregunta5)


        rg_p1.setOnCheckedChangeListener { group, checkedId ->
            p1_correcta = when(checkedId) {
                R.id.rb_p1_opcion_corecta ->1
                else -> 0
            }
        }


        rg_p2.setOnCheckedChangeListener { group, checkedId ->
            p2_correcta = when(checkedId) {
                R.id.rb_p2_opcion_corecta ->1
                else -> 0
            }
        }


        rg_p3.setOnCheckedChangeListener { group, checkedId ->
            p3_correcta = when(checkedId) {
                R.id.rb_p3_opcion_corecta ->1
                else -> 0
            }
        }


        rg_p4.setOnCheckedChangeListener { group, checkedId ->
            p4_correcta += when(checkedId) {
                R.id.rb_p4_opcion_corecta ->1
                else -> 0
            }
        }


        rg_p5.setOnCheckedChangeListener { group, checkedId ->
            p5_correcta = when(checkedId) {
                R.id.rb_p5_opcion_corecta -> 1
                else -> 0
            }
        }



        var btn_confirmar= findViewById<Button>(R.id.btn_confirmar)
        btn_confirmar.setOnClickListener {
            var correcta=p1_correcta+p2_correcta+p3_correcta+p4_correcta+p5_correcta
            Toast.makeText(this, "Tu puntaje es: $correcta", Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}