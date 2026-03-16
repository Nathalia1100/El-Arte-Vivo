package com.example.artevivo

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FormularioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val nombre = findViewById<EditText>(R.id.etNombre)
        val edad = findViewById<EditText>(R.id.etEdad)
        val correo = findViewById<EditText>(R.id.etCorreo)
        val ciudad = findViewById<EditText>(R.id.etCiudad)
        val spinner = findViewById<Spinner>(R.id.spinnerTaller)
        val boton = findViewById<Button>(R.id.btnEnviar)

        val talleres = arrayOf("Baile", "Pintura", "Música", "Teatro")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, talleres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        boton.setOnClickListener {

            val intent = Intent(this, ConfirmacionActivity::class.java)

            intent.putExtra("nombre", nombre.text.toString())
            intent.putExtra("edad", edad.text.toString())
            intent.putExtra("correo", correo.text.toString())
            intent.putExtra("ciudad", ciudad.text.toString())
            intent.putExtra("taller", spinner.selectedItem.toString())

            startActivity(intent)
        }
    }
}