package com.example.perinatalcalculators

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class T21RiskActivity : AppCompatActivity() {

    private lateinit var agePicker: Spinner
    private lateinit var bpdInput: EditText
    private lateinit var humerusInput: EditText
    private lateinit var femurInput: EditText
    private lateinit var aprioriInput: EditText
    private lateinit var nuchalFoldSwitch: Switch
    private lateinit var absentNBSwitch: Switch
    private lateinit var pyelectasisSwitch: Switch
    private lateinit var echogenicBowelSwitch: Switch
    private lateinit var cardiacFocusSwitch: Switch
    private lateinit var riskResult: TextView
    private lateinit var aprioriResult: TextView
    private lateinit var nfLRResult: TextView
    private lateinit var nbLRResult: TextView
    private lateinit var pyelectasisLRResult: TextView
    private lateinit var echoLRResult: TextView
    private lateinit var cardiacLRResult: TextView
    private lateinit var humerusLRResult: TextView
    private lateinit var femurLRResult: TextView

    private var selectedAge = ""
    private var ageRiskNum = 0f

    private val ages = arrayOf("20", "21", "22", "23", "24", "25", "26", "27", "28", "29",
        "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "42", "44", "45",
        "46", "47", "48", "49", "50")

    private val riskByAge = mapOf(
        "20" to 1140f, "21" to 1130f, "22" to 1110f, "23" to 1090f, "24" to 1060f,
        "25" to 1030f, "26" to 990f, "27" to 940f, "28" to 880f, "29" to 810f,
        "30" to 720f, "31" to 630f, "32" to 540f, "33" to 441f, "34" to 351f,
        "35" to 272f, "36" to 205f, "37" to 153f, "38" to 114f, "39" to 85f,
        "40" to 65f, "42" to 42f, "44" to 30f, "45" to 27f, "46" to 24f,
        "47" to 22f, "48" to 21f, "49" to 20f, "50" to 19f
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_t21_risk)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "T21 Risk Assessment"

        initializeViews()
        setupAgePicker()
        setupSwitchListeners()
    }

    private fun initializeViews() {
        agePicker = findViewById(R.id.agePicker)
        bpdInput = findViewById(R.id.bpdInput)
        humerusInput = findViewById(R.id.humerusInput)
        femurInput = findViewById(R.id.femurInput)
        aprioriInput = findViewById(R.id.aprioriInput)
        nuchalFoldSwitch = findViewById(R.id.nuchalFoldSwitch)
        absentNBSwitch = findViewById(R.id.absentNBSwitch)
        pyelectasisSwitch = findViewById(R.id.pyelectasisSwitch)
        echogenicBowelSwitch = findViewById(R.id.echogenicBowelSwitch)
        cardiacFocusSwitch = findViewById(R.id.cardiacFocusSwitch)
        riskResult = findViewById(R.id.riskResult)
        aprioriResult = findViewById(R.id.aprioriResult)
        nfLRResult = findViewById(R.id.nfLRResult)
        nbLRResult = findViewById(R.id.nbLRResult)
        pyelectasisLRResult = findViewById(R.id.pyelectasisLRResult)
        echoLRResult = findViewById(R.id.echoLRResult)
        cardiacLRResult = findViewById(R.id.cardiacLRResult)
        humerusLRResult = findViewById(R.id.humerusLRResult)
        femurLRResult = findViewById(R.id.femurLRResult)

        findViewById<Button>(R.id.calculateButton).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            reset()
        }
    }

    private fun setupAgePicker() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, ages)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        agePicker.adapter = adapter

        agePicker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedAge = ages[position]
                ageRiskNum = riskByAge[selectedAge] ?: 0f
                aprioriResult.text = "1:%.0f".format(ageRiskNum)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupSwitchListeners() {
        nuchalFoldSwitch.setOnCheckedChangeListener { _, isChecked ->
            nfLRResult.text = if (isChecked) "17" else ""
        }

        absentNBSwitch.setOnCheckedChangeListener { _, isChecked ->
            nbLRResult.text = if (isChecked) "7" else ""
        }

        pyelectasisSwitch.setOnCheckedChangeListener { _, isChecked ->
            pyelectasisLRResult.text = if (isChecked) "2" else ""
        }

        echogenicBowelSwitch.setOnCheckedChangeListener { _, isChecked ->
            echoLRResult.text = if (isChecked) "6" else ""
        }

        cardiacFocusSwitch.setOnCheckedChangeListener { _, isChecked ->
            cardiacLRResult.text = if (isChecked) "3" else ""
        }
    }

    private fun calculate() {
        // Validation
        if (selectedAge.isEmpty() && aprioriInput.text.toString().isEmpty()) {
            showError("You did not select an age")
            riskResult.text = ""
            return
        }

        val aprioriText = aprioriInput.text.toString()
        if (aprioriText.isNotEmpty()) {
            try {
                aprioriText.toFloat()
            } catch (e: NumberFormatException) {
                showError("apriori risk must be a number")
                riskResult.text = ""
                aprioriInput.text.clear()
                return
            }
        }

        // Get likelihood ratios from switches
        val nuchalFoldLR = if (nuchalFoldSwitch.isChecked) 17f else 1f
        val absentNBLR = if (absentNBSwitch.isChecked) 6.58f else 1f
        val pyelectasisLR = if (pyelectasisSwitch.isChecked) 1.9f else 1f
        val echogenicBowelLR = if (echogenicBowelSwitch.isChecked) 6.1f else 1f
        val cardiacFocusLR = if (cardiacFocusSwitch.isChecked) 2.8f else 1f

        // Calculate bone measurement likelihood ratios
        val bpdText = bpdInput.text.toString()
        val bpdNum = if (bpdText.isEmpty()) 1f else bpdText.toFloatOrNull() ?: 1f

        val femurText = femurInput.text.toString()
        val femurNum = femurText.toFloatOrNull() ?: 0f
        val femurLR = if (femurNum == 0f) {
            femurLRResult.text = ""
            1f
        } else {
            val femurExpected = -9.3105f + 0.9028f * bpdNum
            if (femurNum / femurExpected <= 0.91f) {
                femurLRResult.text = "3"
                2.7f
            } else {
                femurLRResult.text = ""
                1f
            }
        }

        val humerusText = humerusInput.text.toString()
        val humerusNum = humerusText.toFloatOrNull() ?: 0f
        val humerusLR = if (humerusNum == 0f) {
            humerusLRResult.text = ""
            1f
        } else {
            val humerusExpected = -7.9404f + 0.8492f * bpdNum
            if (humerusNum / humerusExpected <= 0.9f) {
                humerusLRResult.text = "8"
                7.5f
            } else {
                humerusLRResult.text = ""
                1f
            }
        }

        // Calculate total likelihood ratio
        val totalLR = nuchalFoldLR * absentNBLR * pyelectasisLR * echogenicBowelLR *
                cardiacFocusLR * femurLR * humerusLR

        // Calculate final risk
        val aprioriNum = if (aprioriText.isEmpty()) {
            ageRiskNum
        } else {
            aprioriText.toFloat()
        }

        val calculatedRisk = aprioriNum / (totalLR + 1 - 1 / totalLR)

        riskResult.text = "1:%.0f".format(calculatedRisk)
    }

    private fun reset() {
        agePicker.setSelection(0)
        bpdInput.text.clear()
        humerusInput.text.clear()
        femurInput.text.clear()
        aprioriInput.text.clear()
        nuchalFoldSwitch.isChecked = false
        absentNBSwitch.isChecked = false
        pyelectasisSwitch.isChecked = false
        echogenicBowelSwitch.isChecked = false
        cardiacFocusSwitch.isChecked = false
        clearResults()
        selectedAge = ""
        ageRiskNum = 0f
    }

    private fun clearResults() {
        riskResult.text = ""
        aprioriResult.text = ""
        nfLRResult.text = ""
        nbLRResult.text = ""
        pyelectasisLRResult.text = ""
        echoLRResult.text = ""
        cardiacLRResult.text = ""
        humerusLRResult.text = ""
        femurLRResult.text = ""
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