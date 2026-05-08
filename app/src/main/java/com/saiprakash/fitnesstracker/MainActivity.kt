package com.saiprakash.fitnesstracker

import android.hardware.Sensor; import android.hardware.SensorEvent; import android.hardware.SensorEventListener
import android.hardware.SensorManager; import android.os.Bundle; import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat; import java.util.*

data class WorkoutEntry(val icon: String, val type: String, val duration: Int, val calories: Int, val date: String)

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sm: SensorManager
    private var stepSensor: Sensor? = null
    private var totalSteps = 0
    private val log = mutableListOf<WorkoutEntry>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        sm = getSystemService(SENSOR_SERVICE) as SensorManager
        stepSensor = sm.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
        setupWorkoutButtons()
        setupBMI()
        refreshStats()
    }

    private fun sdf() = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())

    private fun setupWorkoutButtons() {
        data class W(val id: Int, val icon: String, val type: String, val dur: Int, val cal: Int)
        listOf(
            W(R.id.btnRun,  "🏃", "Running",  30, 320),
            W(R.id.btnCycle,"🚴", "Cycling",  45, 280),
            W(R.id.btnGym,  "💪", "Gym",      60, 420),
            W(R.id.btnYoga, "🧘", "Yoga",     30, 160),
            W(R.id.btnSwim, "🏊", "Swimming", 40, 350)
        ).forEach { w ->
            findViewById<Button>(w.id).setOnClickListener {
                log.add(WorkoutEntry(w.icon, w.type, w.dur, w.cal, sdf()))
                refreshStats(); updateLogUI()
                Toast.makeText(this, "${w.icon} ${w.type} logged! +${w.cal} kcal burned", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupBMI() {
        findViewById<Button>(R.id.btnBMI).setOnClickListener {
            val wt = findViewById<EditText>(R.id.etWeight).text.toString().toFloatOrNull()
            val ht = findViewById<EditText>(R.id.etHeight).text.toString().toFloatOrNull()
            if (wt != null && ht != null && ht > 0) {
                val bmi = wt / ((ht/100f) * (ht/100f))
                val cat = when { bmi < 18.5f -> "Underweight 🟡"; bmi < 25f -> "Normal ✅"; bmi < 30f -> "Overweight 🟠"; else -> "Obese 🔴" }
                val ideal = String.format("%.1f", 22f * (ht/100f) * (ht/100f))
                findViewById<TextView>(R.id.tvBMI).text = "BMI: ${"%.1f".format(bmi)}  |  $cat\nIdeal weight for your height: ~${ideal}kg"
            } else Toast.makeText(this, "Please enter valid weight and height", Toast.LENGTH_SHORT).show()
        }
    }

    private fun refreshStats() {
        val totalCal = log.sumOf { it.calories }
        val totalMin = log.sumOf { it.duration }
        findViewById<TextView>(R.id.tvSteps).text    = "$totalSteps"
        findViewById<TextView>(R.id.tvCal).text      = "${totalCal + (totalSteps * 0.04).toInt()} kcal"
        findViewById<TextView>(R.id.tvDist).text     = "${"%.2f".format(totalSteps * 0.0008)} km"
        findViewById<TextView>(R.id.tvWorkouts).text = "${log.size} workouts"
        findViewById<TextView>(R.id.tvTime).text     = "$totalMin min"
    }

    private fun updateLogUI() {
        val c = findViewById<LinearLayout>(R.id.logContainer)
        c.removeAllViews()
        log.reversed().forEach { e ->
            TextView(this).apply {
                text = "${e.icon} ${e.type}  •  ${e.duration} min  •  ${e.calories} kcal\n📅 ${e.date}"
                setPadding(0, 8, 0, 8); textSize = 13f; setTextColor(0xFF2E7D32.toInt())
            }.also { c.addView(it) }
        }
    }

    override fun onResume()  { super.onResume();  stepSensor?.let { sm.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) } }
    override fun onPause()   { super.onPause();   sm.unregisterListener(this) }
    override fun onSensorChanged(e: SensorEvent?) { if (e?.sensor?.type == Sensor.TYPE_STEP_COUNTER) { totalSteps = e.values[0].toInt(); refreshStats() } }
    override fun onAccuracyChanged(s: Sensor?, a: Int) {}
}
