package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    data class Question(
        val text: String,
        val options: List<String>,
        val correctAnswerIndex: Int
    )

    private val originalQuestions = listOf(
        Question(
            "Which state of India houses the iconic Eden Gardens cricket ground?",
            listOf("Gujarat", "Madhya Pradesh", "West Bengal", "Punjab"),
            2
        ),
        Question(
            "Which country will host the 2026 Asian Games?",
            listOf("China", "Japan", "Philippines", "Vietnam"),
            0
        ),
        Question(
            "Which planet is known as the Red Planet?",
            listOf("Earth", "Mars", "Jupiter", "Venus"),
            1
        ),
        Question(
            "Largest cricket ground in the world, by capacity is located in which country?",
            listOf("Australia", "India", "England", "South Africa"),
            1
        ),
        Question(
            "Which gas do plants absorb from the atmosphere?",
            listOf("Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"),
            1
        ),
        Question(
            "Who invented the telephone?",
            listOf("Albert Einstein", "Alexander Graham Bell", "Isaac Newton", "Thomas Edison"),
            1
        ),
        Question(
            "Which is the largest planet in our Solar System?",
            listOf("Earth", "Saturn", "Jupiter", "Mars"),
            2
        ),
        Question(
            "Which element has the chemical symbol 'O'?",
            listOf("Gold", "Osmium", "Oxygen", "Oxide"),
            2
        ),
        Question(
            "What is the boiling point of water at sea level?",
            listOf("100°C", "90°C", "80°C", "120°C"),
            0
        ),
        Question(
            "Which Indian city is known as the 'Pink City'?",
            listOf("Udaipur", "Jodhpur", "Jaipur", "Bikaner"),
            2
        ),
        Question(
            "Which continent is the Sahara Desert located in?",
            listOf("Asia", "Africa", "South America", "Australia"),
            1
        ),
        Question(
            "In which year did the Titanic sink?",
            listOf("1910", "1912", "1920", "1905"),
            1
        ),
        Question(
            "Which language is used for Android app development?",
            listOf("Swift", "Kotlin", "Ruby", "C#"),
            1
        ),
        Question(
            "Our country is a spritual country ,theirs .....religious.",
            listOf("is", "are", "also", "have"),
            0
        ),
        Question(
            "Our sir teachers Mathematics ..... English",
            listOf("across", "besides", "beside", "both"),
            1
        )

    )

    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private var score = 0
    private var correctAnswerIndex = 0

    private lateinit var questionText: TextView
    private lateinit var resultImage: ImageView
    private lateinit var optionButtons: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        questionText = findViewById(R.id.questionText)
        resultImage = findViewById(R.id.resultImage)
        resultImage.visibility = View.GONE

        optionButtons = listOf(
            findViewById(R.id.option1),
            findViewById(R.id.option2),
            findViewById(R.id.option3),
            findViewById(R.id.option4)
        )

       resetQuiz()

        questions = originalQuestions.shuffled()
        showQuestion()

        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index)
            }
        }
    }

    private fun resetQuiz() {
        score = 0
        currentIndex = 0
        questions = originalQuestions.shuffled()
        showQuestion()
    }


    private fun showQuestion() {
        val question = questions[currentIndex]
        val shuffledOptions = question.options.shuffled()
        correctAnswerIndex = shuffledOptions.indexOf(question.options[question.correctAnswerIndex])
        questionText.text = question.text
        optionButtons.forEachIndexed { index, button ->
            button.text = shuffledOptions[index]
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        if (selectedIndex == correctAnswerIndex) {
            score++
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show()
            resultImage.setImageResource(R.drawable.correct)
        } else {
            Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show()
            resultImage.setImageResource(R.drawable.wrong)
        }

        resultImage.visibility = View.VISIBLE

        Handler(Looper.getMainLooper()).postDelayed({
            resultImage.visibility = View.GONE
            currentIndex++
            if (currentIndex < questions.size) {
                showQuestion()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questions.size)
                startActivity(intent)
                finish()
            }
        }, 1500)
    }
}
