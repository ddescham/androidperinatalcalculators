package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class GDMInsulinActivity : AppCompatActivity() {

    private lateinit var gestAgePicker: Spinner
    private lateinit var weightInput: EditText
    private lateinit var weightSwitch: Switch
    private lateinit var lisproResult: TextView
    private lateinit var lantusResult: TextView
    private lateinit var nphAMResult: TextView
    private lateinit var nphPMResult: TextView
    private lateinit var regularAMResult: TextView
    private lateinit var regularPMResult: TextView

    private var gestAgeMultiplier = 0f
    private var selectedGestAge = ""

    private val gestAges = arrayOf("12", "13", "14", "15", "16", "17", "18", "19", "20", "21",
        "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35",
        "36", "37", "38", "39", "40")

    private val insulinMultiplierMap = mapOf(
        "12" to 0.7f, "13" to 0.7f, "14" to 0.8f, "15" to 0.8f, "16" to 0.8f,
        "17" to 0.8f, "18" to 0.8f, "19" to 0.8f, "20" to 0.8f, "21" to 0.8f,
        "22" to 0.8f, "23" to 0.8f, "24" to 0.8f, "25" to 0.8f, "26" to 0.9f,
        "27" to 0.9f, "28" to 0.9f, "29" to 0.9f, "30" to 0.9f, "31" to 0.9f,
        "32" to 0.9f, "33" to 0.9f, "34" to 0.9f, "35" to 0.9f, "36" to 0.9f,
        "37" to 0.9f, "38" to 0.9f, "39" to 0.9f, "40" to 0.9f
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gdm_insulin)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "GDM Insulin Calculator"

        initializeViews()
        setupGestAgePicker()
    }

    private fun initializeViews() {
        gestAgePicker = findViewById(R.id.gestAgePicker)
        weightInput = findViewById(R.id.weightInput)
        weightSwitch = findViewById(R.id.weightSwitch)
        lisproResult = findViewById(R.id.lisproResult)
        lantusResult = findViewById(R.id.lantusResult)
        nphAMResult = findViewById(R.id.nphAMResult)
        nphPMResult = findViewById(R.id.nphPMResult)
        regularAMResult = findViewById(R.id.regularAMResult)
        regularPMResult = findViewById(R.id.regularPMResult)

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
                selectedGestAge = gestAges[position]
                gestAgeMultiplier = insulinMultiplierMap[selectedGestAge] ?: 0f
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun calculate() {
        val weightText = weightInput.text.toString()

        // Validation
        if (selectedGestAge.isEmpty()) {
            showError("You did not select an age")
            clearResults()
            return
        }

        if (weightText.isEmpty()) {
            showError("You did not enter a weight")
            clearResults()
            return
        }

        val weight = try {
            weightText.toFloat()
        } catch (e: NumberFormatException) {
            showError("Weight must be a number")
            clearResults()
            return
        }

        // Convert weight to kg if needed
        // Switch ON = kg, Switch OFF = lbs (convert to kg)
        val weightKg = if (weightSwitch.isChecked) {
            weight
        } else {
            weight / 2.2f
        }

        // Calculate insulin doses
        val baseInsulin = weightKg * gestAgeMultiplier

        val nphAM = baseInsulin * 0.4489f
        val nphPM = baseInsulin * 0.165f
        val regularAM = baseInsulin * 0.2211f
        val regularPM = baseInsulin * 0.165f
        val lispro = (baseInsulin / 2f) / 3f
        val lantus = (baseInsulin / 2f) / 2f

        // Display results
        lisproResult.text = "%.0f units".format(lispro)
        lantusResult.text = "%.0f units".format(lantus)
        nphAMResult.text = "%.0f units".format(nphAM)
        nphPMResult.text = "%.0f units".format(nphPM)
        regularAMResult.text = "%.0f units".format(regularAM)
        regularPMResult.text = "%.0f units".format(regularPM)
    }

    private fun reset() {
        gestAgePicker.setSelection(0)
        weightInput.text.clear()
        weightSwitch.isChecked = false
        clearResults()
        selectedGestAge = ""
        gestAgeMultiplier = 0f
    }

    private fun clearResults() {
        lisproResult.text = ""
        lantusResult.text = ""
        nphAMResult.text = ""
        nphPMResult.text = ""
        regularAMResult.text = ""
        regularPMResult.text = ""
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