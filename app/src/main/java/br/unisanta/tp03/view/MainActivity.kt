package br.unisanta.tp03.view

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.tp03.R
import br.unisanta.tp03.dao.AlunoDao
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets -> val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNomeAluno = findViewById<EditText>(R.id.edtNomeAluno)
        val edtTurmaAluno = findViewById<EditText>(R.id.edtTurmaAluno)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)
    val fabAvanca = findViewById<FloatingActionButton>(R.id.fabAvanca)
        val dao = AlunoDao()
        btnSalvar.setOnClickListener{
            val nomeAluno = edtNomeAluno.text.toString()
            val turmaAluno = edtTurmaAluno.text.toString()
            dao.salvar(nomeAluno, turmaAluno)
            Log.d("Estado", "Salvo")
        }
        fabAvanca.setOnClickListener{
            val intent = Intent(this, AlunoActivity::class.java)
            startActivity(intent)
        }
        }
}