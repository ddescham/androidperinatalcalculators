package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.roundToInt

class VBACRiskOfficeActivity : AppCompatActivity() {

    private lateinit var agePicker: Spinner
    private lateinit var bmiPicker: Spinner
    private lateinit var aaSwitch: Switch
    private lateinit var hispanicSwitch: Switch
    private lateinit var vagDelSinceSwitch: Switch
    private lateinit var previousVagSwitch: Switch
    private lateinit var recurrentSwitch: Switch
    private lateinit var resultText: TextView

    private var agePoints = 0f
    private var bmiPoints = 0f
    private var selectedAge = ""
    private var selectedBMI = ""

    private val ages = arrayOf("--", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24",
        "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38",
        "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50")

    private val bmis = arrayOf("--", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24",
        "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38",
        "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52",
        "53", "54", "55", "56", "57", "58", "59", "60", "61", "62", "63", "64", "65", "66",
        "67", "68", "69", "70", "71", "72", "73", "74", "75")

    private val agePointsMap = mapOf(
        "15" to 13.75f, "16" to 13.5f, "17" to 13f, "18" to 12.75f, "19" to 12.25f,
        "20" to 11.85f, "21" to 11.25f, "22" to 11f, "23" to 10.6f, "24" to 10.15f,
        "25" to 9.9f, "26" to 9.5f, "27" to 9f, "28" to 8.6f, "29" to 8.15f,
        "30" to 7.9f, "31" to 7.5f, "32" to 7.15f, "33" to 6.75f, "34" to 6.4f,
        "35" to 5.9f, "36" to 5.5f, "37" to 5f, "38" to 4.75f, "39" to 4.15f,
        "40" to 4f, "41" to 3.8f, "43" to 2.9f, "44" to 2.5f, "45" to 2f,
        "46" to 1.75f, "47" to 1.4f, "48" to 0.9f, "49" to 0.5f, "50" to 0f
    )

    private val bmiPointsMap = mapOf(
        "15" to 36f, "16" to 35.5f, "17" to 35f, "18" to 34.5f, "19" to 33.8f,
        "20" to 33f, "21" to 32.5f, "22" to 32f, "23" to 31.5f, "24" to 30.8f,
        "25" to 30f, "26" to 29.5f, "27" to 29f, "28" to 28.5f, "29" to 27.8f,
        "30" to 27f, "31" to 26.5f, "32" to 25.8f, "33" to 24.5f, "34" to 24.8f,
        "35" to 24f, "36" to 23.5f, "37" to 23f, "38" to 22.5f, "39" to 21.8f,
        "40" to 21f, "41" to 20.5f, "42" to 20f, "43" to 19.2f, "44" to 18.8f,
        "45" to 18f, "46" to 17.5f, "47" to 16.8f, "48" to 16.2f, "49" to 15.5f,
        "50" to 15f, "51" to 14.5f, "52" to 14f, "53" to 13.2f, "54" to 12.5f,
        "55" to 12f, "56" to 11.5f, "57" to 10.9f, "58" to 10.2f, "59" to 9.5f,
        "60" to 9f, "61" to 8.6f, "62" to 7.9f, "63" to 7.5f, "64" to 6.8f,
        "65" to 6.1f, "66" to 5.5f, "67" to 5f, "68" to 4f, "69" to 3.5f,
        "70" to 3f, "71" to 2.5f, "72" to 2f, "73" to 1.5f, "74" to 0.5f, "75" to 0f
    )

    private val probabilityMap = mapOf(
        1 to "<5%", 2 to "<5%", 3 to "<5%", 4 to "<5%", 5 to "<5%",
        6 to "<5%", 7 to "<5%", 8 to "<5%", 9 to "<5%", 10 to "<5%",
        11 to "<5%", 12 to "<5%", 13 to "<5%", 14 to "<5%", 15 to "<5%",
        16 to "<5%", 17 to "<5%", 18 to "5%", 19 to "6%", 20 to "6.5%",
        21 to "7%", 22 to "7.5%", 23 to "8.5%", 24 to "9.5%", 25 to "10%",
        26 to "11%", 27 to "12%", 28 to "13%", 29 to "14.5%", 30 to "16%",
        31 to "16%", 32 to "18.5%", 33 to "20%", 34 to "21%", 35 to "23%",
        36 to "25%", 37 to "27.5%", 38 to "29%", 39 to "31.5%", 40 to "33.5%",
        41 to "36%", 42 to "38%", 43 to "41%", 44 to "43%", 45 to "45.5%",
        46 to "48%", 47 to "50%", 48 to "53%", 49 to "55%", 50 to "58%",
        51 to "60%", 52 to "62.5%", 53 to "65%", 54 to "67%", 55 to "69%",
        56 to "71%", 57 to "73.5%", 58 to "75%", 59 to "77%", 60 to "79%",
        61 to "80.5%", 62 to "82%", 63 to "83%", 64 to "85%", 65 to "86%",
        66 to "87%", 67 to "88%", 68 to "89%", 69 to "90%", 70 to "91%",
        71 to "92%", 72 to "93%", 73 to "93%", 74 to "94%", 75 to "94%",
        76 to "95%", 77 to "95%", 78 to "96%", 79 to "96%", 80 to "97%",
        81 to "97%", 82 to "97%", 83 to "97%", 84 to "98%", 85 to "98%",
        86 to "98%", 87 to "98%", 88 to "99%", 89 to "99%", 90 to "99%"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vbac_office)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "VBAC Risk in Office"

        initializeViews()
        setupPickers()
    }

    private fun initializeViews() {
        agePicker = findViewById(R.id.agePicker)
        bmiPicker = findViewById(R.id.bmiPicker)
        aaSwitch = findViewById(R.id.aaSwitch)
        hispanicSwitch = findViewById(R.id.hispanicSwitch)
        vagDelSinceSwitch = findViewById(R.id.vagDelSinceSwitch)
        previousVagSwitch = findViewById(R.id.previousVagSwitch)
        recurrentSwitch = findViewById(R.id.recurrentSwitch)
        resultText = findViewById(R.id.resultText)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun setupPickers() {
        val ageAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, ages)
        ageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        agePicker.adapter = ageAdapter

        agePicker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedAge = ages[position]
                agePoints = agePointsMap[selectedAge] ?: 0f
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        val bmiAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, bmis)
        bmiAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        bmiPicker.adapter = bmiAdapter

        bmiPicker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedBMI = bmis[position]
                bmiPoints = bmiPointsMap[selectedBMI] ?: 0f
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun calculate() {
        // Validation
        if (selectedAge.isEmpty() || selectedAge == "--") {
            showError("You did not select an age")
            resultText.text = ""
            return
        }

        if (selectedBMI.isEmpty() || selectedBMI == "--") {
            showError("You did not select a BMI")
            resultText.text = ""
            return
        }

        if (agePoints == 0f) {
            showError("You did not select an age")
            resultText.text = ""
            return
        }

        if (bmiPoints == 0f) {
            showError("You did not select a BMI")
            resultText.text = ""
            return
        }

        // Calculate points from switches
        val aaPoints = if (aaSwitch.isChecked) 0f else 7f
        val hispanicPoints = if (hispanicSwitch.isChecked) 0f else 7f
        val vagDelSincePoints = if (vagDelSinceSwitch.isChecked) 10f else 0f
        val previousVagPoints = if (previousVagSwitch.isChecked) 9f else 0f
        val recurrentPoints = if (recurrentSwitch.isChecked) 0f else 6.5f

        // Calculate total
        val totalPoints = agePoints + bmiPoints + aaPoints + hispanicPoints +
                vagDelSincePoints + previousVagPoints + recurrentPoints

        val roundedPoints = totalPoints.roundToInt()

        // Get probability
        val probability = probabilityMap[roundedPoints] ?: "Unknown"

        resultText.text = probability
    }

    private fun reset() {
        agePicker.setSelection(0)
        bmiPicker.setSelection(0)
        aaSwitch.isChecked = false
        hispanicSwitch.isChecked = false
        vagDelSinceSwitch.isChecked = false
        previousVagSwitch.isChecked = false
        recurrentSwitch.isChecked = false
        resultText.text = ""
        agePoints = 0f
        bmiPoints = 0f
        selectedAge = ""
        selectedBMI = ""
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