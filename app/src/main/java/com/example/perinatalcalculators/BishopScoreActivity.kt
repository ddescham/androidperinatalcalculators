package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class BishopScoreActivity : AppCompatActivity() {

    private lateinit var positionPicker: Spinner
    private lateinit var consistencyPicker: Spinner
    private lateinit var dilationPicker: Spinner
    private lateinit var effacementPicker: Spinner
    private lateinit var stationPicker: Spinner
    private lateinit var totalResult: TextView

    private var positionPoints = -1f
    private var consistencyPoints = -1f
    private var dilationPoints = -1f
    private var effacementPoints = -1f
    private var stationPoints = -1f

    private val positions = arrayOf("--", "Posterior", "Midposition", "Anterior")
    private val consistencies = arrayOf("--", "Firm", "Medium", "Soft")
    private val dilations = arrayOf("--", "Closed", "1-2", "3-4", "5-6")
    private val effacements = arrayOf("--", "0-30", "40-50", "60-70", "80")
    private val stations = arrayOf("--", "-3", "-2", "-1,0", "+1-2")

    private val positionPointsMap = mapOf(
        "--" to -1f, "Posterior" to 0f, "Midposition" to 1f, "Anterior" to 2f
    )

    private val consistencyPointsMap = mapOf(
        "--" to -1f, "Firm" to 0f, "Medium" to 1f, "Soft" to 2f
    )

    private val dilationPointsMap = mapOf(
        "--" to -1f, "Closed" to 0f, "1-2" to 1f, "3-4" to 2f, "5-6" to 3f
    )

    private val effacementPointsMap = mapOf(
        "--" to -1f, "0-30" to 0f, "40-50" to 1f, "60-70" to 2f, "80" to 3f
    )

    private val stationPointsMap = mapOf(
        "--" to -1f, "-3" to 0f, "-2" to 1f, "-1,0" to 2f, "+1-2" to 3f
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bishop_score)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Bishop Score"

        initializeViews()
        setupPickers()
    }

    private fun initializeViews() {
        positionPicker = findViewById(R.id.positionPicker)
        consistencyPicker = findViewById(R.id.consistencyPicker)
        dilationPicker = findViewById(R.id.dilationPicker)
        effacementPicker = findViewById(R.id.effacementPicker)
        stationPicker = findViewById(R.id.stationPicker)
        totalResult = findViewById(R.id.totalResult)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun setupPickers() {
        setupSpinner(positionPicker, positions, positionPointsMap) { positionPoints = it }
        setupSpinner(consistencyPicker, consistencies, consistencyPointsMap) { consistencyPoints = it }
        setupSpinner(dilationPicker, dilations, dilationPointsMap) { dilationPoints = it }
        setupSpinner(effacementPicker, effacements, effacementPointsMap) { effacementPoints = it }
        setupSpinner(stationPicker, stations, stationPointsMap) { stationPoints = it }
    }

    private fun setupSpinner(spinner: Spinner, data: Array<String>,
                             pointsMap: Map<String, Float>, onSelect: (Float) -> Unit) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, data)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                onSelect(pointsMap[data[position]] ?: -1f)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun calculate() {
        // Validation
        if (positionPoints == -1f) {
            showError("You did not select a position")
            totalResult.text = ""
            return
        }
        if (consistencyPoints == -1f) {
            showError("You did not select a consistency")
            totalResult.text = ""
            return
        }
        if (dilationPoints == -1f) {
            showError("You did not select a dilation")
            totalResult.text = ""
            return
        }
        if (effacementPoints == -1f) {
            showError("You did not select an effacement")
            totalResult.text = ""
            return
        }
        if (stationPoints == -1f) {
            showError("You did not select a station")
            totalResult.text = ""
            return
        }

        // Calculate total score
        val totalScore = positionPoints + consistencyPoints + dilationPoints +
                effacementPoints + stationPoints

        totalResult.text = "%.0f".format(totalScore)
    }

    private fun reset() {
        positionPicker.setSelection(0)
        consistencyPicker.setSelection(0)
        dilationPicker.setSelection(0)
        effacementPicker.setSelection(0)
        stationPicker.setSelection(0)
        totalResult.text = ""
        positionPoints = -1f
        consistencyPoints = -1f
        dilationPoints = -1f
        effacementPoints = -1f
        stationPoints = -1f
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