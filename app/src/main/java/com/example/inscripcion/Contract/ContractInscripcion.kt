package com.example.inscripcion.Contract

interface ContractInscripcion {


    interface View {
        fun mostrarMensaje(mensaje: String)
        fun mostrarResultado(nombre: String, carrera: String, promedio: Double)
    }

    interface PresenterInscripcion {
        fun enviarInscripcion(nombre: String, carrera: String, promedio: Double)
    }

    interface ModelInscripcion {
        fun calcularMontoFinal(promedio: Double): Double
        fun obtenerDescuento(promedio: Double): Double
    }




}