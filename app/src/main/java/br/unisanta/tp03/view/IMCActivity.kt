package br.unisanta.tp03.view

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.tp03.R
import br.unisanta.tp03.dao.AlunoDao
import com.google.android.material.floatingactionbutton.FloatingActionButton

class IMCActivity : AppCompatActivity(R.layout.activity_imcactivity) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets -> val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtPeso = findViewById<EditText>(R.id.edtPeso)
        val edtAltura = findViewById<EditText>(R.id.edtAltura)
        val btnIMC = findViewById<Button>(R.id.btnIMC)
        val txtIMC = findViewById<TextView>(R.id.txtResultadoIMC)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fabVoltarIMC)

        btnIMC.setOnClickListener {
            val peso = edtPeso.text.toString().toDouble()
            val altura = edtAltura.text.toString().toDouble()

            val imc = peso / (altura * altura)
            if(imc > 0) {
                txtIMC.setText("Seu IMC é ${imc}")
            }

            fabVolta.setOnClickListener{
                val intent = Intent(this, AlunoActivity::class.java)
                startActivity(intent)        }
        }
}}