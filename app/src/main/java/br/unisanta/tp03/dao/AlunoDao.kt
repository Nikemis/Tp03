package br.unisanta.tp03.dao

import br.unisanta.tp03.model.Aluno

class AlunoDao {
    companion object{
        private var aluno:Aluno? = null
    }
    fun salvar(nome:String, turma:String) {
        aluno = Aluno(nome,turma)
    }
    fun buscar():Aluno? {
        return aluno
    }
}