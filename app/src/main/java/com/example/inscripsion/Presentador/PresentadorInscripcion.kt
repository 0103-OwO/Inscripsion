package com.example.inscripsion.Presentador

import android.view.Display
import com.example.inscripsion.Contrato.ContratoInscripcion
import com.example.inscripsion.Modelo.ModeloInscripsion

class PresentadorInscripcion(private val vista: ContratoInscripcion.vista): ContratoInscripcion.presentador {
    private val modelo : ContratoInscripcion.modelo = ModeloInscripsion()

    override  fun calcularBeca(promedio: Float, pago: Float){
        if(modelo.validacion(promedio)){
            val a = modelo.calcularBeca(promedio,pago)
            vista.showBeca(a)
        }
        else{
            vista.showError("El promedio es incorrecto")
        }
    }
}