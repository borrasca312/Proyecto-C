package com.miempresa.cliente

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private var contador = 0
    private lateinit var txtContador: TextView
    private lateinit var dbRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtContador = findViewById(R.id.txtContador)
        val btnIncrementar: Button = findViewById(R.id.btnIncrementar)

        // Apuntamos a la referencia "contador" en Firebase
        dbRef = FirebaseDatabase.getInstance().getReference("contador")

        btnIncrementar.setOnClickListener {
            contador++
            txtContador.text = contador.toString()
            // Guardamos el valor directamente en la clave "valor"
            dbRef.child("valor").setValue(contador)
        }
    }
}
