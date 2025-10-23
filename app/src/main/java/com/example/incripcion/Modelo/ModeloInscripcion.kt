package com.example.incripcion.Modelo
import com.example.incripcion.Contrato.ContratoInscripcion
class ModeloInscripcion: ContratoInscripcion.Modelo{

    private val monto = 1500.0

    override fun DescuentoTotal(promedio: Double): Double {
        return if (promedio >= 9) {
            monto * 0.20
        } else if (promedio >= 8) {
            monto * 0.10
        } else {
            0.0  // ⚠ aquí cambias 0f por 0.0
        }
    }



    override fun TotalApagar(promedio: Double): Double {
        val descuento = DescuentoTotal(promedio)
        return (monto - descuento).toDouble()
    }


}

