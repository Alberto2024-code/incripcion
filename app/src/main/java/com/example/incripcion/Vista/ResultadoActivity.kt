package com.example.incripcion.Vista

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import com.example.incripcion.R

class ResultadoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        // Obtener referencias de los TextView
        val tvNombre = findViewById<TextView>(R.id.tvNombre)
        val tvMatricula = findViewById<TextView>(R.id.tvMatricula)
        val tvCarrera = findViewById<TextView>(R.id.tvCarrera)
        val tvPromedio = findViewById<TextView>(R.id.tvPromedio)
        val tvMontoBase = findViewById<TextView>(R.id.tvMontoBase)
        val tvDescuento = findViewById<TextView>(R.id.tvDescuento)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        // Recibir datos de MainActivity via Intent
        val nombre = intent.getStringExtra("nombre")
        val matricula = intent.getStringExtra("matricula")
        val carrera = intent.getStringExtra("carrera")
        val promedio = intent.getFloatExtra("promedio", 0f)
        val montoBase = intent.getFloatExtra("montoBase", 1500f)
        val descuento = intent.getFloatExtra("descuento", 0f)
        val total = intent.getFloatExtra("total", montoBase - descuento)

        // Mostrar los datos en los TextView
        tvNombre.text = "Nombre: $nombre"
        tvMatricula.text = "Matrícula: $matricula"
        tvCarrera.text = "Carrera: $carrera"
        tvPromedio.text = "Promedio: $promedio"
        tvMontoBase.text = "Monto Base: $montoBase"
        tvDescuento.text = "Descuento: $descuento"
        tvTotal.text = "Total a pagar: $total"
    }
}
