package com.example.quiz.viewModel

import android.R
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class QuestionCardViewModel: ViewModel() {

    val questoes = arrayOf(
        "Qual o nome do herói que pessoas que fedem a queijo usam?",
        "Que tipo de personagem utilizamos para caunterar o Sigma?",
        "A frase 'Vou botar o headphone no talo' é de qual personagem?"
    )
    val respostas = arrayOf(
        arrayOf("Winston", "Mercy", "Genji", "Sigma"),
        arrayOf("Zarya", "Hanzo", "")
    )


    private val _numeroQuestao = MutableLiveData<Int>()
    var questao: LiveData<Int> = _numeroQuestao

    fun onQuestionChange(newQuestion:  Int) {

        _numeroQuestao.value = newQuestion

    }

}