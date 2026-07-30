package com.example.trilhafacil // Mantenha o package original do seu projeto

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState: Bundle?)
        setContentView(R.layout.activity_main)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val editEntrada = findViewById<EditText>(R.id.editEntrada)
        val btnDisparar = findViewById<Button>(R.id.btnDisparar)

        btnDisparar.setOnClickListener {
            val texto = editEntrada.text.toString()

            if (texto.isEmpty()) {
                Toast.makeText(this, "Digite algo!", Toast.LENGTH_SHORT).show()
            } else {
                txtResultado.text = "Você digitou: $texto"
                Toast.makeText(this, "Sucesso!", Toast.LENGTH_SHORT).show()
                editEntrada.text.clear()
            }
        }
    }
}
