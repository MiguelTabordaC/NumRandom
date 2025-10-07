package com.example.numrandom

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.numrandom.R.*
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(layout.activity_main)
        val numeroIntroducido : EditText = findViewById<EditText>(R.id.entradaValor)
        val boton : Button = findViewById(id.button2)
        val mensajeSalida : TextView = findViewById(id.salidaValor)
        val numeroAleatorio = Random.nextInt(1,101)
        var cont : Int = 0

        boton.setOnClickListener {
            //recogermos el valor
            cont++
            val valorIntroducido = numeroIntroducido.text.toString().toIntOrNull()
            if (valorIntroducido == null) mensajeSalida.text ="Debe introducir un valor"
            else if(numeroAleatorio < valorIntroducido) mensajeSalida.text = "mas bajo"
            else if(numeroAleatorio > valorIntroducido) mensajeSalida.text = "mas alto"
            else mensajeSalida.text="Correcto, Has usado $cont intentos"
        }



    }
}


