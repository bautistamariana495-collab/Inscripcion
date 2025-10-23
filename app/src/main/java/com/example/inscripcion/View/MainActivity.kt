package com.example.inscripcion

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.Contract.ContractInscripcion
import com.example.inscripcion.Presenter.PresenterInscripcion
import com.example.inscripcion.View.ResultadoActivity

class MainActivity : AppCompatActivity(), ContractInscripcion.View {

    private lateinit var presenter: ContractInscripcion.PresenterInscripcion
    private lateinit var edtNombre: EditText
    private lateinit var edtMatricula: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spnCarrera: Spinner
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Activar diseño edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_main)

        // Aplicar padding según barras del sistema
        val mainView = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializar componentes
        edtNombre = findViewById(R.id.edtnombre)
        edtMatricula = findViewById(R.id.edtmatricula)
        edtPromedio = findViewById(R.id.edtPromedio)
        spnCarrera = findViewById(R.id.spnOpcion)
        btnEnviar = findViewById(R.id.btnEnviar)

        // Configurar Spinner con opciones de carrera
        val carreras = arrayOf("Ingeniería en TI", "Diseño Digital", "Administración", "Contaduría", "Psicología")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)
        spnCarrera.adapter = adapter

        // Inicializar Presenter
        presenter = PresenterInscripcion(this)

        // Acción del botón
        btnEnviar.setOnClickListener {
            val nombre = edtNombre.text.toString()
            val carrera = spnCarrera.selectedItem.toString()
            val promedioStr = edtPromedio.text.toString()

            val promedio = promedioStr.toDoubleOrNull()
            if (nombre.isBlank() || promedio == null) {
                mostrarMensaje("Completa todos los campos correctamente")
            } else {
                presenter.enviarInscripcion(nombre, carrera, promedio)
            }
        }
    }

    override fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarResultado(nombre: String, carrera: String, promedio: Double) {
        val intent = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("nombre", nombre)
            putExtra("carrera", carrera)
            putExtra("promedio", promedio)
        }
        startActivity(intent)
    }
}