package com.example.inscripcion.Presenter

import com.example.inscripcion.Contract.ContractInscripcion

class PresenterInscripcion(private val view: ContractInscripcion.View) : ContractInscripcion.PresenterInscripcion{
    override fun enviarInscripcion(
        nombre: String,
        carrera: String,
        promedio: Double
    ) {
        if (nombre.isBlank() || carrera.isBlank()) {
            view.mostrarMensaje("Completa todos los campos correctamente")
        } else {
            view.mostrarResultado(nombre, carrera, promedio)
        }

    }
}