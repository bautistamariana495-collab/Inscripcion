package com.example.inscripcion.Model

import com.example.inscripcion.Contract.ContractInscripcion

class ModelInscripcion: ContractInscripcion.ModelInscripcion {

    override fun calcularMontoFinal(promedio: Double): Double {
        val base = 1000.0
        val descuento = obtenerDescuento(promedio)
        return base * (1 - descuento)
    }

    override fun obtenerDescuento(promedio: Double): Double {
        return when {
            promedio >= 9.5 -> 0.40
            promedio >= 8.5 -> 0.20
            else -> 0.0
        }
    }

}