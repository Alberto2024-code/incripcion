package com.example.incripcion.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.incripcion.Contrato.ContratoInscripcion
import com.example.incripcion.Modelo.ModeloInscripcion
import com.example.incripcion.Presentador.PresentadorInscripcion
import com.example.incripcion.R

class MainActivity : AppCompatActivity(), ContratoInscripcion.Vista {

    // Presentador
    private lateinit var presentador: ContratoInscripcion.Presentador

    // Elementos del layout
    private lateinit var edtMatricula: EditText
    private lateinit var edtNombre: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spinnerCarrera: Spinner
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Ajuste de insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializar el presentador
        presentador = PresentadorInscripcion(this)

        // Referencias a los elementos
        edtMatricula = findViewById(R.id.edtMatricula)
        edtNombre = findViewById(R.id.edtNombre)
        edtPromedio = findViewById(R.id.edtPromedio)
        spinnerCarrera = findViewById(R.id.spinnerCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)

        // Llenar Spinner con opciones
        val opcionesCarrera = arrayOf(
            "Ingeniería en TI",
            "Mecatronica",
            "Administración",
            "Contabilidad",

        )
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesCarrera
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCarrera.adapter = adapter

        // Listener del botón
        btnEnviar.setOnClickListener {
            val matricula = edtMatricula.text.toString()
            val nombre = edtNombre.text.toString()
            val promedio = edtPromedio.text.toString().toDoubleOrNull() ?: 0.0
            val carrera = spinnerCarrera.selectedItem.toString()

            // Llamar al presentador para calcular el descuento
            presentador.calcularDescuento(promedio)
            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("matricula", matricula)
            intent.putExtra("carrera", carrera)
            intent.putExtra("promedio", promedio)
            intent.putExtra("montoBase", 1000f)

            startActivity(intent)
        }
    }

    // Implementación de la Vista
    override fun showDescuento(descuento: Double) {
        // Mostrar descuento al usuario
        Toast.makeText(this, "Descuento: $descuento", Toast.LENGTH_SHORT).show()
    }

    override fun showTotalApagar(total: Double) {
        // Mostrar total a pagar al usuario
        Toast.makeText(this, "Total a pagar: $total", Toast.LENGTH_SHORT).show()
    }

    override fun showError(msj: String) {
        Toast.makeText(this, msj, Toast.LENGTH_SHORT).show()
    }
}
