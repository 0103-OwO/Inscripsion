package com.example.inscripsion.Modelo

import com.example.inscripsion.Contrato.ContratoInscripcion

class ModeloInscripsion: ContratoInscripcion.modelo {

    override  fun calcularBeca(promedio: Float, pago: Float): Float {
        var r = pago;
        if(promedio >= 9.5){
            r = pago * .60f
        } else if (promedio>=8.5){
            r = pago * .80f
        }
        return r
    }

    override fun validacion(promedio: Float): Boolean{
        return if (promedio >= 0.0 && promedio<=10)true else false
    }
}