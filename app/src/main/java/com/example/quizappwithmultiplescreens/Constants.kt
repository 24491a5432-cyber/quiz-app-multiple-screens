package com.example.quizappwithmultiplescreens

object Constants {

    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val CORRECT_ANSWERS: String = "correct_answers"

    fun getQuestions(): ArrayList<Question> {
        val questionsList = ArrayList<Question>()

        val que1 = Question(
            1, "What is the capital of France?",
            listOf("Berlin", "Madrid", "Paris", "Rome"),
            2
        )
        questionsList.add(que1)

        val que2 = Question(
            2, "Which planet is known as the Red Planet?",
            listOf("Earth", "Mars", "Jupiter", "Saturn"),
            1
        )
        questionsList.add(que2)

        val que3 = Question(
            3, "What is the largest ocean on Earth?",
            listOf("Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean"),
            3
        )
        questionsList.add(que3)

        val que4 = Question(
            4, "Who wrote 'Romeo and Juliet'?",
            listOf("Charles Dickens", "William Shakespeare", "Mark Twain", "Jane Austen"),
            1
        )
        questionsList.add(que4)

        val que5 = Question(
            5, "What is the smallest prime number?",
            listOf("0", "1", "2", "3"),
            2
        )
        questionsList.add(que5)

        return questionsList
    }
}
