package com.miempresa.dashboard

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    private lateinit var txtContador: TextView
    private lateinit var tvAlerta: TextView
    private lateinit var btnReiniciar: Button
    private lateinit var rootLayout: ConstraintLayout

    private lateinit var db: DatabaseReference
    private var limiteAlerta = 10

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind UI
        txtContador = findViewById(R.id.txtContador)
        tvAlerta = findViewById(R.id.tvAlerta)
        btnReiniciar = findViewById(R.id.btnReiniciar)
        rootLayout = findViewById(R.id.rootLayout)

        // Firebase DB
        db = FirebaseDatabase.getInstance().getReference("contador")

        // Listener para valor del contador en tiempo real
        db.addValueEventListener(object : ValueEventListener { // <<-- CAMBIO AQUÍ
            override fun onDataChange(snapshot: DataSnapshot) {
                val valor = snapshot.getValue(Int::class.java) ?: 0
                txtContador.text = valor.toString()

                // Alerta visual si se pasa del límite
                if (valor >= limiteAlerta) {
                    rootLayout.setBackgroundColor(Color.parseColor("#FF3B30")) // rojo neon
                    tvAlerta.text = "⚠️ Límite alcanzado: $valor"
                } else {
                    rootLayout.setBackgroundColor(Color.parseColor("#1E1E1E")) // gris normal
                    tvAlerta.text = "Estado: Normal"
                }
            }

            override fun onCancelled(error: DatabaseError) {
                tvAlerta.text = "Error al leer contador"
            }
        })

        // Botón para reiniciar Cliente
        btnReiniciar.setOnClickListener {
            db.child("reiniciar").setValue(true)
        }
    }
}
