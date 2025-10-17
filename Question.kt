package com.example.questionmodule

class Question {
    val sQuestions = arrayOf("Merkur je prvi planet u Sunčevom Sustavu",
        "Venera je treći planet u Sunčevom Sustavu", "Zemlja je planet u Sunčevom Sustavu")
    val bAnswers = booleanArrayOf(true,false,false)

    fun getQuestion(number: Int): String {
        return sQuestions[number]
    }

    fun getAnswer(number: Int): Boolean {
        return bAnswers[number]
    }
}