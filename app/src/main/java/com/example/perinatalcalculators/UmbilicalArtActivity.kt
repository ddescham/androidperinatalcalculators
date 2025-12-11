package com.example.perinatalcalculators

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.ln
import kotlin.math.pow

class UmbilicalArtActivity : AppCompatActivity() {

    private lateinit var weeksInput: EditText
    private lateinit var sd50Result: TextView
    private lateinit var sd95Result: TextView
    private lateinit var ri50Result: TextView
    private lateinit var ri95Result: TextView
    private lateinit var pi50Result: TextView
    private lateinit var pi95Result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_umbilical_art)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Umbilical Art Ref Range"

        initializeViews()
    }

    private fun initializeViews() {
        weeksInput = findViewById(R.id.weeksInput)
        sd50Result = findViewById(R.id.sd50Result)
        sd95Result = findViewById(R.id.sd95Result)
        ri50Result = findViewById(R.id.ri50Result)
        ri95Result = findViewById(R.id.ri95Result)
        pi50Result = findViewById(R.id.pi50Result)
        pi95Result = findViewById(R.id.pi95Result)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun calculate() {
        val weeksText = weeksInput.text.toString()

        if (weeksText.isEmpty()) {
            showError("Please enter gestational age in weeks")
            clearResults()
            return
        }

        val weeks = try {
            weeksText.toDouble()
        } catch (e: NumberFormatException) {
            showError("Weeks must be a number")
            clearResults()
            return
        }

        // Validation
        if (weeks < 1 || weeks > 43) {
            showError("WEEKS must be between 1 and 43")
            clearAll()
            return
        }

        // Calculate SD (Systolic/Diastolic ratio)
        val sd95 = (0.005 * weeks.pow(2)) - (0.4361 * weeks) + 12.632
        val sd50 = 63.131 * weeks.pow(-0.9125)

        // Calculate RI (Resistive Index)
        val ri95 = (0.0001 * weeks * weeks) - (0.015 * weeks) + 1.1262
        val ri50 = (0.00006 * weeks * weeks) - (0.0146 * weeks) + 1.0244

        // Calculate PI (Pulsatility Index)
        val pi95 = (-0.000009 * weeks.pow(3)) + (0.0014 * weeks.pow(2)) - (0.0853 * weeks) + 2.8347
        val pi50 = (-0.7459 * ln(weeks)) + 3.4923

        // Display results
        sd50Result.text = "%.2f".format(sd50)
        sd95Result.text = "%.2f".format(sd95)
        ri50Result.text = "%.2f".format(ri50)
        ri95Result.text = "%.2f".format(ri95)
        pi50Result.text = "%.2f".format(pi50)
        pi95Result.text = "%.2f".format(pi95)
    }

    private fun reset() {
        weeksInput.text.clear()
        clearResults()
    }

    private fun clearAll() {
        weeksInput.text.clear()
        clearResults()
    }

    private fun clearResults() {
        sd50Result.text = ""
        sd95Result.text = ""
        ri50Result.text = ""
        ri95Result.text = ""
        pi50Result.text = ""
        pi95Result.text = ""
    }

    private fun showError(message: String) {
        AlertDialog.Builder(this)
            .setTitle(message)
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}