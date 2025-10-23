package com.example.inscripsion.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripsion.R

class MainActivityFicha : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_ficha)

        val bundle=intent.extras
        val res= bundle?.getString("resultado")

        val btnRegresar: Button=findViewById<Button>(R.id.btnRegresar)

        val nombre = intent.getStringExtra("Nombre")
        val carrera = intent.getStringExtra("Carrera")
        val promedio = intent.getFloatExtra("Promedio", 0f)
        val pago = intent.getStringExtra("Pago",)

        val tvNombre = findViewById<TextView>(R.id.edtNombre)
        val tvCarrera = findViewById<TextView>(R.id.edtCarrera)
        val tvPromedio = findViewById<TextView>(R.id.edtPromedio)
        val tvPago = findViewById<TextView>(R.id.edtPago)

        tvNombre.text = "Nombre: $nombre"
        tvCarrera.text = "Carrera: $carrera"
        tvPromedio.text = "Promedio: $promedio"
        tvPago.text = "Pago final: $pago"

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnRegresar.setOnClickListener {
            val intent: Intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}