package com.example.inscripsion.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripsion.Contrato.ContratoInscripcion
import com.example.inscripsion.Presentador.PresentadorInscripcion
import com.example.inscripsion.R

class MainActivity: AppCompatActivity(), ContratoInscripcion.vista {

    private lateinit var presentador: ContratoInscripcion.presentador

    private lateinit var txtResultado: TextView

    fun setPresentador(presentador: ContratoInscripcion.presentador) {
        this.presentador = presentador
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnSiguiente: Button=findViewById<Button>(R.id.btnSiguiente)

        val txtNombre: EditText =findViewById<EditText>(R.id.edtNombre)
        txtResultado=findViewById<EditText>(R.id.edtPago)
        val spinner: Spinner = findViewById<Spinner>(R.id.spnSelect)

        val opciones=arrayOf("Agrobiotecnologia","Administrador de Proyectos","Procesos Alimentarios","TI","Mecatronica","Mercadotecnia", "Gastronomia","Mecanica Automotriz","Construccion", "Contaduria",)
        val adaptador= ArrayAdapter(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, opciones)
        adaptador.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        spinner.adapter=adaptador

        val txtPromedio: EditText =findViewById<EditText>(R.id.edtPromedio)

        presentador = PresentadorInscripcion(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnSiguiente.setOnClickListener {
            val nombre = txtNombre.text.toString()
            val carrera = spinner.selectedItem.toString()
            val promedio = txtPromedio.text.toString().toFloat()
            val pago = txtResultado.text.toString().toFloat()
            presentador.calcularBeca(promedio,pago)

            val beca = txtResultado.text.toString()

            val intent = Intent(this, MainActivityFicha::class.java)
            intent.putExtra("Nombre",nombre)
            intent.putExtra("Carrera",carrera)
            intent.putExtra("Promedio",promedio)
            intent.putExtra("Pago", beca)
            startActivity(intent)
        }
    }

    override fun showBeca(beca: Float){
        txtResultado.text ="${beca}"
    }
    override fun showError(msg: String){
        txtResultado.text= msg
    }
}