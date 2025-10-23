package com.example.inscripcion.View

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.R

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)

        // Ajuste visual edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Obtener datos enviados desde MainActivity
        val nombre = intent.getStringExtra("nombre") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        // Cálculo del monto final
        val montoBase = 1000.0
        val descuento = when {
            promedio >= 9.5 -> 0.40
            promedio >= 8.5 -> 0.20
            else -> 0.0
        }
        val montoFinal = montoBase * (1 - descuento)

        // Referencias a los TextView del layout
        val txtNombre = findViewById<TextView>(R.id.txtNombre)
        val txtCarrera = findViewById<TextView>(R.id.txtCarrera)
        val txtPromedio = findViewById<TextView>(R.id.txtPromedio)
        val txtMontoBase = findViewById<TextView>(R.id.txtMontoBase)
        val txtDescuento = findViewById<TextView>(R.id.txtDescuento)
        val txtMontoFinal = findViewById<TextView>(R.id.txtMontoFinal)

        // Mostrar los datos en pantalla
        txtNombre.text = "Nombre: $nombre"
        txtCarrera.text = "Carrera: $carrera"
        txtPromedio.text = "Promedio: $promedio"
        txtMontoBase.text = "Monto base: $${"%.2f".format(montoBase)}"
        txtDescuento.text = "Descuento aplicado: ${descuento * 100}%"
        txtMontoFinal.text = "Monto final: $${"%.2f".format(montoFinal)}"
    }
}