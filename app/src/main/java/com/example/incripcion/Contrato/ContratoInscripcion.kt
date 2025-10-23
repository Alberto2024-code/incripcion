package com.example.incripcion.Contrato

interface ContratoInscripcion {

    interface Modelo
    {
        fun  DescuentoTotal(promedio:Double):Double;
        fun TotalApagar(descuento:Double):Double


    }
    interface  Presentador{

        fun calcularTotalApagar(descuento:Double)
        fun  calcularDescuento(promedio:Double);


    }
    interface  Vista{
        fun showTotalApagar(descuento:Double);
        fun showDescuento(promedio:Double)
        fun showError(msj: String)
    }
}