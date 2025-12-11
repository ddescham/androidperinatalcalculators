package com.example.perinatalcalculators

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private val calculatorNames = arrayOf(
        "Extreme Prematurity Calculator",
        "VBAC Risk in Office",
        "VBAC Risk on Admission",
        "GDM Insulin Calculator",
        "MCA Dopplers",
        "CVR Calculator",
        "T21 Risk Assessment",
        "Umbilical Art Ref Range",
        "Preterm VBAC Risk",
        "Bishop Score"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.calculatorListView)

        // Set up the adapter for the ListView
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            calculatorNames
        )
        listView.adapter = adapter

        // Handle item clicks
        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            navigateToCalculator(position)
        }
    }

    private fun navigateToCalculator(position: Int) {
        val intent = when (position) {
            0 -> Intent(this, ExtremPrematurityActivity::class.java)
            1 -> Intent(this, VBACRiskOfficeActivity::class.java)
            2 -> Intent(this, VBACRiskAdmissionActivity::class.java)
            3 -> Intent(this, GDMInsulinActivity::class.java)
            4 -> Intent(this, MCADopplersActivity::class.java)
            5 -> Intent(this, CVRCalculatorActivity::class.java)
            6 -> Intent(this, T21RiskActivity::class.java)
            7 -> Intent(this, UmbilicalArtActivity::class.java)
            8 -> Intent(this, PretermVBACActivity::class.java)
            // 9 -> Intent(this, InsulinSteroidsActivity::class.java)
            9-> Intent(this, BishopScoreActivity::class.java)
            else -> null
        }

        intent?.let {
            startActivity(it)
        }
    }
}