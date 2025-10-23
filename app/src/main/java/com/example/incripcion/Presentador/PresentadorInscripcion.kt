package com.example.incripcion.Presentador
import com.example.incripcion.Contrato.ContratoInscripcion
import com.example.incripcion.Modelo.ModeloInscripcion
class PresentadorInscripcion(private val vista: ContratoInscripcion.Vista): ContratoInscripcion.Presentador {

    private val modelo: ContratoInscripcion.Modelo= ModeloInscripcion();

    override fun calcularDescuento(promedio: Double) {
        val descuento = modelo.DescuentoTotal(promedio)

        vista.showTotalApagar(descuento);
    }

    override fun calcularTotalApagar(descuento: Double) {
        val total = modelo.TotalApagar(descuento)
        vista.showTotalApagar(total)    }
}