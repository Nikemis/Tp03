package br.unisanta.tp03.view

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.tp03.R
import br.unisanta.tp03.dao.AlunoDao
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlunoActivity : AppCompatActivity(R.layout.activity_aluno) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txtNomeAluno = findViewById<TextView>(R.id.txtNomeAluno)
        val txtTurmaAluno = findViewById<TextView>(R.id.txtTurmaAluno)
        val txtRaAluno = findViewById<TextView>(R.id.txtRA)

        val fabIMC = findViewById<FloatingActionButton>(R.id.fbIMC)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fabVolta)
        val dao = AlunoDao()
        txtNomeAluno.setText("Nome: ${dao.buscar()?.nome}")
        txtTurmaAluno.setText("Turma: ${dao.buscar()?.turma}")
        txtRaAluno.setText("RA: ${(1000..2000).random()}")

        fabIMC.setOnClickListener{
            val intent = Intent(this, IMCActivity::class.java)
            startActivity(intent)
        }
        fabVolta.setOnClickListener{
            finish()
        }

    }
}