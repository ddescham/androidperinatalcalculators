package com.example.perinatalcalculators

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class CVRCalculatorActivity : AppCompatActivity() {

    private lateinit var widthInput: EditText
    private lateinit var lengthInput: EditText
    private lateinit var heightInput: EditText
    private lateinit var headCircInput: EditText
    private lateinit var volumeResult: TextView
    private lateinit var cvrResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cvr_calculator)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "CVR Calculator"

        initializeViews()
    }

    private fun initializeViews() {
        widthInput = findViewById(R.id.widthInput)
        lengthInput = findViewById(R.id.lengthInput)
        heightInput = findViewById(R.id.heightInput)
        headCircInput = findViewById(R.id.headCircInput)
        volumeResult = findViewById(R.id.volumeResult)
        cvrResult = findViewById(R.id.cvrResult)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun calculate() {
        val widthText = widthInput.text.toString()
        val lengthText = lengthInput.text.toString()
        val heightText = heightInput.text.toString()
        val hcText = headCircInput.text.toString()

        // Validation
        if (hcText.isEmpty()) {
            showError("A numeric HC must be entered")
            clearAll()
            return
        }

        if (widthText.isEmpty()) {
            showError("A numeric Width must be entered")
            clearAll()
            return
        }

        if (heightText.isEmpty()) {
            showError("A numeric Height must be entered")
            clearAll()
            return
        }

        if (lengthText.isEmpty()) {
            showError("A numeric Length must be entered")
            clearAll()
            return
        }

        val width = try {
            widthText.toFloat()
        } catch (e: NumberFormatException) {
            showError("Width must be a number")
            clearAll()
            return
        }

        val length = try {
            lengthText.toFloat()
        } catch (e: NumberFormatException) {
            showError("Length must be a number")
            clearAll()
            return
        }

        val height = try {
            heightText.toFloat()
        } catch (e: NumberFormatException) {
            showError("Height must be a number")
            clearAll()
            return
        }

        val headCirc = try {
            hcText.toFloat()
        } catch (e: NumberFormatException) {
            showError("Head circumference must be a number")
            clearAll()
            return
        }

        // Calculate volume
        // Convert mm to cm (multiply by 0.1) and apply ellipsoid coefficient (0.52)
        val volume = (width * 0.1f) * (height * 0.1f) * (length * 0.1f) * 0.52f

        // Calculate CVR (volume divided by head circumference)
        val cvr = volume / headCirc

        // Display results
        volumeResult.text = "%.2f cm³".format(volume)
        cvrResult.text = "%.2f".format(cvr)
    }

    private fun reset() {
        widthInput.text.clear()
        lengthInput.text.clear()
        heightInput.text.clear()
        headCircInput.text.clear()
        clearResults()
    }

    private fun clearAll() {
        widthInput.text.clear()
        lengthInput.text.clear()
        heightInput.text.clear()
        headCircInput.text.clear()
        clearResults()
    }

    private fun clearResults() {
        volumeResult.text = ""
        cvrResult.text = ""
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