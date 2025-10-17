package com.example.questionmodule

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Podaci o pitanju
data class Item(val question: String, val answer: Boolean)

// Klasa koja drži pitanja i odgovore
class Question {
    private val questions = arrayOf(
        "Android je programski jezik?",
        "Kotlin je služben jezik za Android?",
        "JavaScript se koristi za Android aplikacije?"
    )

    private val answers = arrayOf(
        false,
        true,
        false
    )

    fun getQuestion(index: Int) = questions[index]
    fun getAnswer(index: Int) = answers[index]
    fun getLength() = questions.size
}

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuestion: TextView
    private lateinit var btnTrue: Button
    private lateinit var btnFalse: Button

    private val questionBank = Question()
    private lateinit var questionsList: ArrayList<Item>
    private var currentQuestion = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicijalizacija UI elemenata
        tvQuestion = findViewById(R.id.tv_question)
        btnTrue = findViewById(R.id.btn_true)
        btnFalse = findViewById(R.id.btn_false)

        // Kreiranje liste pitanja
        questionsList = ArrayList()
        for (i in 0 until questionBank.getLength()) {
            questionsList.add(Item(questionBank.getQuestion(i), questionBank.getAnswer(i)))
        }

        // Prikaz prvog pitanja
        showQuestion()

        // Listeneri za gumbe
        btnTrue.setOnClickListener {
            checkAnswer(true)
            nextQuestion()
        }

        btnFalse.setOnClickListener {
            checkAnswer(false)
            nextQuestion()
        }

        // Edge-to-edge postavke
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun showQuestion() {
        tvQuestion.text = questionsList[currentQuestion].question
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questionsList[currentQuestion].answer
        tvQuestion.text = if (userAnswer == correctAnswer) "Točno!" else "Krivo!"
    }

    private fun nextQuestion() {
        currentQuestion++
        if (currentQuestion >= questionsList.size) currentQuestion = 0
        showQuestion()
    }
}
