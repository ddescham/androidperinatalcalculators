package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.roundToInt

class VBACRiskAdmissionActivity : AppCompatActivity() {

    private lateinit var agePicker: Spinner
    private lateinit var bmiPicker: Spinner
    private lateinit var gaPicker: Spinner
    private lateinit var dilationPicker: Spinner
    private lateinit var effacementPicker: Spinner
    private lateinit var stationPicker: Spinner
    private lateinit var aaSwitch: Switch
    private lateinit var hispanicSwitch: Switch
    private lateinit var vagDelSinceSwitch: Switch
    private lateinit var previousVagSwitch: Switch
    private lateinit var recurrentSwitch: Switch
    private lateinit var inductionSwitch: Switch
    private lateinit var preeclampsiaSwitch: Switch
    private lateinit var resultText: TextView

    private var agePoints = -1f
    private var bmiPoints = -1f
    private var gaPoints = -1f
    private var dilationPoints = -1f
    private var effacementPoints = -1f
    private var stationPoints = -1f

    private val ages = arrayOf("--", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24",
        "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38",
        "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50")

    private val bmis = arrayOf("--", "15", "20", "25", "30", "35", "40", "45", "50", "55",
        "60", "65", "70", "75")

    private val gestationalAges = arrayOf("--", "37", "38", "39", "40", "41", "42")

    private val dilations = arrayOf("--", "0", "1", "2", "3", "4", "5", "6")

    private val effacements = arrayOf("--", "0", "20", "40", "60", "80", "100")

    private val stations = arrayOf("--", "B", "-5", "-4", "-3", "-2", "-1", "0", "+1", "+2", "+3")

    private val agePointsMap = mapOf(
        "--" to -1f, "15" to 13.75f, "16" to 13.5f, "17" to 13f, "18" to 12.75f, "19" to 12.25f,
        "20" to 11.85f, "21" to 11.25f, "22" to 11f, "23" to 10.6f, "24" to 10.15f,
        "25" to 9.9f, "26" to 9.5f, "27" to 9f, "28" to 8.6f, "29" to 8.15f,
        "30" to 7.9f, "31" to 7.5f, "32" to 7.15f, "33" to 6.75f, "34" to 6.4f,
        "35" to 5.9f, "36" to 5.5f, "37" to 5f, "38" to 4.75f, "39" to 4.15f,
        "40" to 4f, "41" to 3.8f, "43" to 2.9f, "44" to 2.5f, "45" to 2f,
        "46" to 1.75f, "47" to 1.4f, "48" to 0.9f, "49" to 0.5f, "50" to 0f
    )

    private val bmiPointsMap = mapOf(
        "--" to -1f, "15" to 26f, "20" to 24f, "25" to 22f, "30" to 19.5f,
        "35" to 17.5f, "40" to 15.5f, "45" to 13.2f, "50" to 10.9f, "55" to 8.8f,
        "60" to 6.8f, "65" to 4.3f, "70" to 2.2f, "75" to 0f
    )

    private val gaPointsMap = mapOf(
        "--" to -1f, "37" to 5.5f, "38" to 4.5f, "39" to 3.2f,
        "40" to 2f, "41" to 1f, "42" to 0f
    )

    private val dilationPointsMap = mapOf(
        "--" to -1f, "0" to 0f, "1" to 1f, "2" to 2.1f,
        "3" to 3.2f, "4" to 4.5f, "5" to 5.5f, "6" to 6.8f
    )

    private val effacementPointsMap = mapOf(
        "--" to -1f, "0" to 0f, "20" to 1f, "40" to 2f,
        "60" to 2.8f, "80" to 4f, "100" to 4.5f
    )

    private val stationPointsMap = mapOf(
        "--" to -1f, "B" to 0f, "-5" to 0.8f, "-4" to 1.6f, "-3" to 2.8f,
        "-2" to 3.2f, "-1" to 4.2f, "0" to 5f, "+1" to 5.9f, "+2" to 6.8f, "+3" to 7.5f
    )

    private val probabilityMap = mapOf(
        1 to "0", 2 to "<5%", 3 to "<5%", 4 to "<5%", 5 to "<5%",
        6 to "<5%", 7 to "<5%", 8 to "<5%", 9 to "<5%", 10 to "<5%",
        11 to "<5%", 12 to "<5%", 13 to "<5%", 14 to "<5%", 15 to "<5%",
        16 to "<5%", 17 to "<5%", 18 to "<5%", 19 to "<5%", 20 to "<5%",
        21 to "<5%", 22 to "<5%", 23 to "<5%", 24 to "<5%", 25 to "5%",
        26 to "6%", 27 to "6%", 28 to "6%", 29 to "6%", 30 to "8%",
        31 to "8.5%", 32 to "9.5%", 33 to "10%", 34 to "11%", 35 to "12%",
        36 to "13%", 37 to "14%", 38 to "16%", 39 to "18%", 40 to "19%",
        41 to "20%", 42 to "22%", 43 to "23%", 44 to "24%", 45 to "27%",
        46 to "29%", 47 to "31%", 48 to "33%", 49 to "36%", 50 to "39%",
        51 to "40%", 52 to "43%", 53 to "46%", 54 to "49%", 55 to "50%",
        56 to "53%", 57 to "56%", 58 to "59%", 59 to "61%", 60 to "62%",
        61 to "64%", 62 to "65%", 63 to "69%", 64 to "70%", 65 to "72%",
        66 to "74%", 67 to "76%", 68 to "78%", 69 to "80%", 70 to "83%",
        71 to "84%", 72 to "85%", 73 to "86%", 74 to "88%", 75 to "88%",
        76 to "89%", 77 to "89%", 78 to "90%", 79 to "91%", 80 to "93%",
        81 to "93%", 82 to "93%", 83 to "94%", 84 to "94%", 85 to "95%",
        86 to ">95%", 87 to ">95%", 88 to ">95%", 89 to ">95%", 90 to ">95%",
        91 to ">95%", 92 to ">95%", 93 to ">95%", 94 to ">95%", 95 to ">95%",
        96 to ">95%", 97 to ">95%", 98 to ">95%", 99 to "99%", 100 to "99%"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vbac_admission)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "VBAC Risk on Admission"

        initializeViews()
        setupPickers()
    }

    private fun initializeViews() {
        agePicker = findViewById(R.id.agePicker)
        bmiPicker = findViewById(R.id.bmiPicker)
        gaPicker = findViewById(R.id.gaPicker)
        dilationPicker = findViewById(R.id.dilationPicker)
        effacementPicker = findViewById(R.id.effacementPicker)
        stationPicker = findViewById(R.id.stationPicker)
        aaSwitch = findViewById(R.id.aaSwitch)
        hispanicSwitch = findViewById(R.id.hispanicSwitch)
        vagDelSinceSwitch = findViewById(R.id.vagDelSinceSwitch)
        previousVagSwitch = findViewById(R.id.previousVagSwitch)
        recurrentSwitch = findViewById(R.id.recurrentSwitch)
        inductionSwitch = findViewById(R.id.inductionSwitch)
        preeclampsiaSwitch = findViewById(R.id.preeclampsiaSwitch)
        resultText = findViewById(R.id.resultText)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun setupPickers() {
        setupSpinner(agePicker, ages, agePointsMap) { agePoints = it }
        setupSpinner(bmiPicker, bmis, bmiPointsMap) { bmiPoints = it }
        setupSpinner(gaPicker, gestationalAges, gaPointsMap) { gaPoints = it }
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
        if (agePoints == -1f) {
            showError("You did not select an age")
            resultText.text = ""
            return
        }
        if (bmiPoints == -1f) {
            showError("You did not select a BMI")
            resultText.text = ""
            return
        }
        if (gaPoints == -1f) {
            showError("You did not select a gestational age")
            resultText.text = ""
            return
        }
        if (dilationPoints == -1f) {
            showError("You did not select a dilation")
            resultText.text = ""
            return
        }
        if (effacementPoints == -1f) {
            showError("You did not select an effacement")
            resultText.text = ""
            return
        }
        if (stationPoints == -1f) {
            showError("You did not select a station")
            resultText.text = ""
            return
        }

        // Calculate points from switches
        val aaPoints = if (aaSwitch.isChecked) 0f else 4.5f
        val hispanicPoints = if (hispanicSwitch.isChecked) 0f else 7.5f
        val vagDelSincePoints = if (vagDelSinceSwitch.isChecked) 8.5f else 0f
        val previousVagPoints = if (previousVagSwitch.isChecked) 9.7f else 0f
        val recurrentPoints = if (recurrentSwitch.isChecked) 0f else 6.5f
        val inductionPoints = if (inductionSwitch.isChecked) 0f else 4.5f
        val preeclampsiaPoints = if (preeclampsiaSwitch.isChecked) 0f else 5f

        // Calculate total
        val totalPoints = agePoints + bmiPoints + gaPoints + dilationPoints +
                effacementPoints + stationPoints + aaPoints + hispanicPoints +
                vagDelSincePoints + previousVagPoints + recurrentPoints +
                inductionPoints + preeclampsiaPoints

        val roundedPoints = totalPoints.roundToInt()

        // Get probability
        val probability = probabilityMap[roundedPoints] ?: "Unknown"

        resultText.text = probability
    }

    private fun reset() {
        agePicker.setSelection(0)
        bmiPicker.setSelection(0)
        gaPicker.setSelection(0)
        dilationPicker.setSelection(0)
        effacementPicker.setSelection(0)
        stationPicker.setSelection(0)
        aaSwitch.isChecked = false
        hispanicSwitch.isChecked = false
        vagDelSinceSwitch.isChecked = false
        previousVagSwitch.isChecked = false
        recurrentSwitch.isChecked = false
        inductionSwitch.isChecked = false
        preeclampsiaSwitch.isChecked = false
        resultText.text = ""
        agePoints = -1f
        bmiPoints = -1f
        gaPoints = -1f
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