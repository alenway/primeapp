package com.narendra.prime

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    // Declare views
    private lateinit var numberInput: EditText
    private lateinit var calculateButton: FloatingActionButton
    private lateinit var resultText: TextView
    private lateinit var resultDetailsContainer: LinearLayout
    private lateinit var resultIcon: ImageView
    private lateinit var resultDescription: TextView
    private lateinit var factorsContainer: LinearLayout
    private lateinit var factorsText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        // Initialize all views
        numberInput = findViewById(R.id.numberInput)
        calculateButton = findViewById(R.id.calculateButton)
        resultText = findViewById(R.id.resultText)
        resultDetailsContainer = findViewById(R.id.resultDetailsContainer)
        resultIcon = findViewById(R.id.resultIcon)
        resultDescription = findViewById(R.id.resultDescription)
        factorsContainer = findViewById(R.id.factorsContainer)
        factorsText = findViewById(R.id.factorsText)
    }

    private fun setupClickListeners() {
        calculateButton.setOnClickListener {
            calculatePrime()
        }

        // Clear result when user starts typing
        numberInput.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                resetResultUI()
            }
        }
    }

    private fun calculatePrime() {
        val inputText = numberInput.text.toString().trim()

        if (TextUtils.isEmpty(inputText)) {
            showSnackbar("Please enter a number")
            return
        }

        try {
            val number = inputText.toInt()

            if (number < 0) {
                showSnackbar("Please enter a positive whole number")
                return
            }

            if (number > 1_000_000_000) {
                showSnackbar("Number is too large")
                return
            }

            val isPrime = isPrimeNumber(number)
            val factors = if (!isPrime) findFactors(number) else emptyList()
            showResult(number, isPrime, factors)

        } catch (e: NumberFormatException) {
            showSnackbar("Please enter a valid number")
        }
    }

    private fun isPrimeNumber(number: Int): Boolean {
        if (number <= 1) return false
        if (number <= 3) return true
        if (number % 2 == 0 || number % 3 == 0) return false

        var i = 5
        while (i * i <= number) {
            if (number % i == 0 || number % (i + 2) == 0) return false
            i += 6
        }
        return true
    }

    private fun findFactors(number: Int): List<Int> {
        val factors = mutableListOf<Int>()
        for (i in 1..number) {
            if (number % i == 0) {
                factors.add(i)
            }
        }
        return factors
    }

    private fun showResult(number: Int, isPrime: Boolean, factors: List<Int>) {
        if (isPrime) {
            // Prime number result
            resultText.text = "$number is a Prime Number!"
            resultText.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))

            resultIcon.setImageResource(R.drawable.ic_star_outline)
            resultIcon.setColorFilter(resources.getColor(android.R.color.holo_green_dark, null))
            resultDescription.text = "The number $number is only divisible by 1 and itself."

            factorsContainer.visibility = View.GONE

        } else {
            // Not prime number result
            resultText.text = "$number is Not a Prime Number"
            resultText.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))

            resultIcon.setImageResource(R.drawable.ic_x_circle)
            resultIcon.setColorFilter(resources.getColor(android.R.color.holo_red_dark, null))
            resultDescription.text = "The number $number has multiple factors."

            // Show factors
            factorsContainer.visibility = View.VISIBLE
            val factorsString = factors.joinToString(", ")
            factorsText.text = factorsString
        }

        // Show result details
        resultDetailsContainer.visibility = View.VISIBLE
    }

    private fun resetResultUI() {
        resultText.text = "Your result will appear here."
        resultText.setTextColor(resources.getColor(R.color.result_default, null))
        resultDetailsContainer.visibility = View.GONE
        factorsContainer.visibility = View.GONE
    }

    private fun showSnackbar(message: String) {
        val rootView = findViewById<View>(android.R.id.content)
        Snackbar.make(rootView, message, Snackbar.LENGTH_SHORT).show()
    }
}