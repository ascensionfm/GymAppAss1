package com.example.gymnasticapp

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var routine = 1
    private var points = 0
    private var deduction = false
    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            setContentView(R.layout.landscape)
        } else {
            setContentView(R.layout.activity_main)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val performButton: Button = findViewById(R.id.perform)
        val deductionButton: Button = findViewById(R.id.deduction)
        val resetButton: Button = findViewById(R.id.reset)
        val score: TextView = findViewById(R.id.points)
        val elementNumber: TextView = findViewById(R.id.element_number)

        if (savedInstanceState != null) {
            routine = savedInstanceState.getInt("routine", 1)
            points = savedInstanceState.getInt("points", 0)
            deduction = savedInstanceState.getBoolean("deduction", false)
            score.text = points.toString()
            elementNumber.text = getString(R.string.element_number, routine)
            Log.d(TAG, "Restored instance state: routine=$routine, points=$points, deduction=$deduction")
            when {
                routine in 2..4 -> score.setTextColor(Color.parseColor("#0096FF"))
                routine in 5..8 -> score.setTextColor(Color.parseColor("#228B22"))
                routine in 9..11 -> score.setTextColor(Color.parseColor("#F28C28"))
            }
        } else {
            score.text = points.toString()
            elementNumber.text = getString(R.string.element_number, routine)
            Log.d(TAG, "New instance created")
        }


        performButton.setOnClickListener {
            Log.d(TAG, "Perform button clicked")
            when {
                routine in 1..3 && !deduction -> {
                    points += 1
                    routine += 1
                    score.text = points.toString()
                    elementNumber.text = getString(R.string.element_number, routine-1)
                    score.setTextColor(Color.parseColor("#0096FF"))
                    Log.d(TAG, "Routine 1-3: points=$points, routine=$routine")
                }

                routine in 4..7 && !deduction -> {
                    points += 2
                    routine += 1
                    score.text = points.toString()
                    elementNumber.text = getString(R.string.element_number, routine-1)
                    score.setTextColor(Color.parseColor("#228B22"))
                    Log.d(TAG, "Routine 4-7: points=$points, routine=$routine")
                }

                routine in 8..10 && !deduction -> {
                    points += 3
                    routine += 1
                    score.text = points.toString()
                    elementNumber.text = getString(R.string.element_number, routine-1)
                    score.setTextColor(Color.parseColor("#F28C28"))
                    Log.d(TAG, "Routine 8-10: points=$points, routine=$routine")
                }

                routine > 10 -> {
                    Toast.makeText(
                        this,
                        getString(R.string.routine_complete_or_deduction),
                        Toast.LENGTH_SHORT
                    ).show()
                    Log.d(TAG, "Routine complete")
                }

                else -> {
                    Toast.makeText(
                        this,
                        getString(R.string.routine_complete_or_deduction),
                        Toast.LENGTH_SHORT
                    ).show()
                    Log.d(TAG, "Routine complete or deduction made")
                }
            }
        }
        deductionButton.setOnClickListener {
            Log.d(TAG, "Deduction button clicked")
            if (!deduction) {
                deduction = true
                points -= 1
                score.text = points.toString()
                Log.d(TAG, "Deduction applied: points=$points")
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.deduction_already_made),
                    Toast.LENGTH_SHORT
                ).show()
                Log.d(TAG, "Deduction already made")
            }
        }
        resetButton.setOnClickListener {
            Log.d(TAG, "Reset button clicked")
            routine = 1
            points = 0
            deduction = false
            score.text = points.toString()
            elementNumber.text = getString(R.string.element_number, routine)
            score.setTextColor(Color.parseColor("#000000"))
            Log.d(TAG, "Reset performed")
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("routine", routine)
        outState.putInt("points", points)
        outState.putBoolean("deduction", deduction)
        Log.d(TAG, "Saving instance state: routine=$routine, points=$points, deduction=$deduction")
    }
}
