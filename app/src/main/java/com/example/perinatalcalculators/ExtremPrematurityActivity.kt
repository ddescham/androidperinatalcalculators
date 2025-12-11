package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.exp

class ExtremPrematurityActivity : AppCompatActivity() {

    private lateinit var gestAgePicker: Spinner
    private lateinit var weightInput: EditText
    private lateinit var genderSwitch: Switch
    private lateinit var steroidsSwitch: Switch
    private lateinit var singleMultipleSwitch: Switch
    private lateinit var deathResult: TextView
    private lateinit var survivalResult: TextView
    private lateinit var survivalProfoundResult: TextView
    private lateinit var survivalSevereResult: TextView
    private lateinit var deathProfoundResult: TextView
    private lateinit var deathSevereResult: TextView

    private val gestAges = arrayOf("", "22", "23", "24", "25")
    private var selectedGestAge = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_extrem_prematurity)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Extreme Prematurity Calculator"

        initializeViews()
        setupGestAgePicker()
    }

    private fun initializeViews() {
        gestAgePicker = findViewById(R.id.gestAgePicker)
        weightInput = findViewById(R.id.weightInput)
        genderSwitch = findViewById(R.id.genderSwitch)
        steroidsSwitch = findViewById(R.id.steroidsSwitch)
        singleMultipleSwitch = findViewById(R.id.singleMultipleSwitch)
        deathResult = findViewById(R.id.deathResult)
        survivalResult = findViewById(R.id.survivalResult)
        survivalProfoundResult = findViewById(R.id.survivalProfoundResult)
        survivalSevereResult = findViewById(R.id.survivalSevereResult)
        deathProfoundResult = findViewById(R.id.deathProfoundResult)
        deathSevereResult = findViewById(R.id.deathSevereResult)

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
                selectedGestAge = if (gestAges[position].isEmpty()) 0f
                else gestAges[position].toFloat()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun calculate() {
        val weightText = weightInput.text.toString()

        // Validation
        if (weightText.isEmpty() || selectedGestAge == 0f) {
            showError("A numeric weight in grams must be entered between 401 and 1000 or Gestational Age not selected")
            clearResults()
            return
        }

        val weight = try {
            weightText.toFloat()
        } catch (e: NumberFormatException) {
            showError("Weight in grams must be a number between 401 and 1000 or Gestational Age not selected")
            clearResults()
            return
        }

        if (weight < 401 || weight > 1000) {
            showError("A numeric weight in grams must be entered between 401 and 1000 or Gestational Age not selected")
            clearResults()
            return
        }

        // Get gestational age coefficients
        val (gestAgeDeath, gestAgeDeathProfound, gestAgeDeathSevere) = when (selectedGestAge.toInt()) {
            22 -> Triple(1.5741f, 1.6552f, 1.5181f)
            23 -> Triple(0.9598f, 0.9644f, 0.9408f)
            24 -> Triple(0.4721f, 0.4195f, 0.3554f)
            25 -> Triple(0f, 0f, 0f)
            else -> Triple(0f, 0f, 0f)
        }

        // Get gender coefficients
        val (genderDeath, genderDeathProfound, genderDeathSevere) = if (genderSwitch.isChecked) {
            Triple(0.4454f, 0.5898f, 0.7407f)
        } else {
            Triple(0f, 0f, 0f)
        }

        // Get steroids coefficients
        val (steroidsDeath, steroidsDeathProfound, steroidsDeathSevere) = if (steroidsSwitch.isChecked) {
            Triple(0.6062f, 0.6233f, 0.6402f)
        } else {
            Triple(0f, 0f, 0f)
        }

        // Get single/multiple coefficients
        val (gestationsDeath, gestationsDeathProfound, gestationsDeathSevere) = if (singleMultipleSwitch.isChecked) {
            Triple(0.2582f, 0.2751f, 0.3528f)
        } else {
            Triple(0f, 0f, 0f)
        }

        // Calculate death probabilities
        val death = 100 * (1 / (1 + exp(-(3.3900 - (0.005113 * weight) + gestAgeDeath - genderDeath - gestationsDeath - steroidsDeath))))

        val deathProfound = 100 * (1 / (1 + exp(-(4.0874 - (0.004941 * weight) + gestAgeDeathProfound - genderDeathProfound - gestationsDeathProfound - steroidsDeathProfound))))

        val deathSevere = 100 * (1 / (1 + exp(-(5.0599 - (0.005018 * weight) + gestAgeDeathSevere - genderDeathSevere - gestationsDeathSevere - steroidsDeathSevere))))

        // Calculate survival probabilities
        val survival = 100 - death
        val survivalProfound = 100 - deathProfound
        val survivalSevere = 100 - deathSevere

        // Display results
        deathResult.text = "%.0f%%".format(death)
        survivalResult.text = "%.0f%%".format(survival)
        survivalProfoundResult.text = "%.0f%%".format(survivalProfound)
        survivalSevereResult.text = "%.0f%%".format(survivalSevere)
        deathProfoundResult.text = "%.0f%%".format(deathProfound)
        deathSevereResult.text = "%.0f%%".format(deathSevere)
    }

    private fun reset() {
        weightInput.text.clear()
        gestAgePicker.setSelection(0)
        genderSwitch.isChecked = false
        steroidsSwitch.isChecked = false
        singleMultipleSwitch.isChecked = false
        clearResults()
    }

    private fun clearResults() {
        deathResult.text = ""
        survivalResult.text = ""
        survivalProfoundResult.text = ""
        survivalSevereResult.text = ""
        deathProfoundResult.text = ""
        deathSevereResult.text = ""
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