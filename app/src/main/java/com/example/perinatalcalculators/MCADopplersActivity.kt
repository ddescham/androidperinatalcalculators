package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.exp

class MCADopplersActivity : AppCompatActivity() {

    private lateinit var gestAgePicker: Spinner
    private lateinit var mcaInput: EditText
    private lateinit var peakResult: TextView
    private lateinit var momResult: TextView

    private var selectedGestAge = 0f
    private var selectedGestAgeStr = ""

    private val gestAges = arrayOf("18", "19", "20", "21", "22", "23", "24", "25", "26", "27",
        "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mca_dopplers)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "MCA Dopplers"

        initializeViews()
        setupGestAgePicker()
    }

    private fun initializeViews() {
        gestAgePicker = findViewById(R.id.gestAgePicker)
        mcaInput = findViewById(R.id.mcaInput)
        peakResult = findViewById(R.id.peakResult)
        momResult = findViewById(R.id.momResult)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun setupGestAgePicker() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, gestAges)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        gestAgePicker.adapter = adapter

        gestAgePicker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedGestAgeStr = gestAges[position]
                selectedGestAge = selectedGestAgeStr.toFloat()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun calculate() {
        val mcaText = mcaInput.text.toString()

        // Validation
        if (selectedGestAgeStr.isEmpty()) {
            showError("You did not select an age")
            clearResults()
            return
        }

        if (mcaText.isEmpty()) {
            showError("Observed MCA must be entered")
            clearResults()
            return
        }

        val mcaObs = try {
            mcaText.toFloat()
        } catch (e: NumberFormatException) {
            showError("MCA must be a number")
            clearResults()
            return
        }

        // Calculate median peak systolic velocity
        val ageCalc = 0.0464f * selectedGestAge
        val median = 10.071f * exp(ageCalc)

        // Calculate MoM (Multiples of Median)
        val mom = mcaObs / median

        // Display results
        peakResult.text = "%.2f cm/s".format(median)
        momResult.text = "%.2f".format(mom)
    }

    private fun reset() {
        gestAgePicker.setSelection(0)
        mcaInput.text.clear()
        clearResults()
        selectedGestAge = 0f
        selectedGestAgeStr = ""
    }

    private fun clearResults() {
        peakResult.text = ""
        momResult.text = ""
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