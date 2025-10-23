package com.example.inscripsion.Contrato

interface ContratoInscripcion {

    interface modelo {
        fun calcularBeca(promedio: Float, pago: Float): Float
        fun validacion(promedio: Float): Boolean
    }

    interface vista {
        fun showBeca(beca:Float)
        fun showError(msg: String)
    }

    interface presentador{
        fun calcularBeca(promedio: Float, pago: Float)
    }
}