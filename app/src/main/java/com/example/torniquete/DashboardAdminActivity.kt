package com.example.torniquete

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class DashboardAdminActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard_admin)

        val tvHora = findViewById<TextView>(R.id.tv_hora)
        val btnCerrarSesion = findViewById<Button>(R.id.btn_cerrar_sesion)
        val opcionGestionSensores = findViewById<LinearLayout>(R.id.opcion_gestion_sensores)
        val opcionGestionUsuarios = findViewById<LinearLayout>(R.id.opcion_gestion_usuarios)
        val opcionEventos = findViewById<LinearLayout>(R.id.opcion_eventos)
        val opcionBarrera = findViewById<LinearLayout>(R.id.opcion_barrera)

        tvHora.text = "Hora: ${getCurrentTimeString()}"

        opcionGestionSensores.setOnClickListener {
            Toast.makeText(this, "Gestión de Sensores (no implementado)", Toast.LENGTH_SHORT).show()
        }
        opcionGestionUsuarios.setOnClickListener {
            Toast.makeText(this, "Gestión de Usuarios (no implementado)", Toast.LENGTH_SHORT).show()
        }
        opcionEventos.setOnClickListener {
            Toast.makeText(this, "Eventos de Acceso (no implementado)", Toast.LENGTH_SHORT).show()
        }
        opcionBarrera.setOnClickListener {
            Toast.makeText(this, "Movimiento Barrera (no implementado)", Toast.LENGTH_SHORT).show()
        }
        btnCerrarSesion.setOnClickListener {
            Toast.makeText(this, "Cerrar sesión (no implementado)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun getCurrentTimeString(): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }
}