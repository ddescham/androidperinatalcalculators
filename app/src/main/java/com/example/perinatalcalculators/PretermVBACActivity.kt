package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.exp

class PretermVBACActivity : AppCompatActivity() {

    private lateinit var dilationPicker: Spinner
    private lateinit var chtnSwitch: Switch
    private lateinit var diabetesSwitch: Switch
    private lateinit var vagDelSinceSwitch: Switch
    private lateinit var previousVagSwitch: Switch
    private lateinit var recurrentSwitch: Switch
    private lateinit var ghtnSwitch: Switch
    private lateinit var inductionSwitch: Switch
    private lateinit var resultText: TextView

    private var selectedDilation = ""

    private val dilations = arrayOf("--", "0", "1", "2", "3", "4", "5", "6")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preterm_vbac)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Preterm VBAC Risk"

        initializeViews()
        setupDilationPicker()
    }

    private fun initializeViews() {
        dilationPicker = findViewById(R.id.dilationPicker)
        chtnSwitch = findViewById(R.id.chtnSwitch)
        diabetesSwitch = findViewById(R.id.diabetesSwitch)
        vagDelSinceSwitch = findViewById(R.id.vagDelSinceSwitch)
        previousVagSwitch = findViewById(R.id.previousVagSwitch)
        recurrentSwitch = findViewById(R.id.recurrentSwitch)
        ghtnSwitch = findViewById(R.id.ghtnSwitch)
        inductionSwitch = findViewById(R.id.inductionSwitch)
        resultText = findViewById(R.id.resultText)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun setupDilationPicker() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, dilations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        dilationPicker.adapter = adapter

        dilationPicker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedDilation = dilations[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun calculate() {
        // Validation
        if (selectedDilation.isEmpty() || selectedDilation == "--") {
            showError("You did not select a dilation")
            resultText.text = ""
            return
        }

        val dilationValue = selectedDilation.toFloatOrNull() ?: 0f

        // Calculate coefficients based on switches
        val chtnCoef = if (chtnSwitch.isChecked) -0.601f else 0f
        val diabetesCoef = if (diabetesSwitch.isChecked) 0.138f else 0f
        val vagDelSinceCoef = if (vagDelSinceSwitch.isChecked) 0.715f else 0f
        val previousVagCoef = if (previousVagSwitch.isChecked) 0.421f else 0f
        val recurrentCoef = if (recurrentSwitch.isChecked) -0.466f else 0f
        val ghtnCoef = if (ghtnSwitch.isChecked) -2.325f else 0f
        val inductionCoef = if (inductionSwitch.isChecked) -0.729f else 0f

        // Calculate interaction terms
        val dilationCoef = 0.340f * dilationValue

        val diabetesDilationCoef = if (diabetesSwitch.isChecked) {
            -0.419f * dilationValue
        } else {
            0f
        }

        val ghtnDilationCoef = if (ghtnSwitch.isChecked) {
            0.481f * dilationValue
        } else {
            0f
        }

        val ghtnInductionCoef = if (ghtnSwitch.isChecked && inductionSwitch.isChecked) {
            1.583f
        } else {
            0f
        }

        // Calculate total score
        val baseCoef = 0.934f

        val totalScore = baseCoef + chtnCoef + previousVagCoef + vagDelSinceCoef +
                recurrentCoef + dilationCoef + ghtnCoef + diabetesCoef +
                ghtnInductionCoef + inductionCoef + diabetesDilationCoef + ghtnDilationCoef

        // Convert to probability using logistic function
        val probability = 100f * (exp(totalScore) / (1f + exp(totalScore)))

        resultText.text = "%.0f%%".format(probability)
    }

    private fun reset() {
        dilationPicker.setSelection(0)
        chtnSwitch.isChecked = false
        diabetesSwitch.isChecked = false
        vagDelSinceSwitch.isChecked = false
        previousVagSwitch.isChecked = false
        recurrentSwitch.isChecked = false
        ghtnSwitch.isChecked = false
        inductionSwitch.isChecked = false
        resultText.text = ""
        selectedDilation = ""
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