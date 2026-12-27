package com.voyage.app

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.util.Locale
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerContinent: Spinner
    private lateinit var buttonSpin: Button
    private lateinit var textCountry: TextView
    private lateinit var textCity: TextView
    private lateinit var buttonDate: Button
    private lateinit var textCountdown: TextView
    private lateinit var buttonLink: Button

    private var currentCountry: Country? = null
    private var currentCity: String? = null
    private var departureMillis: Long = 0L

    private val handler = Handler(Looper.getMainLooper())
    private val countdownRunnable = object : Runnable {
        override fun run() {
            updateCountdown()
            handler.postDelayed(this, 1000L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerContinent = findViewById(R.id.spinnerContinent)
        buttonSpin = findViewById(R.id.buttonSpin)
        textCountry = findViewById(R.id.textCountry)
        textCity = findViewById(R.id.textCity)
        buttonDate = findViewById(R.id.buttonDate)
        textCountdown = findViewById(R.id.textCountdown)
        buttonLink = findViewById(R.id.buttonLink)

        val continents = listOf("Tous les continents") + Destinations.continents
        spinnerContinent.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            continents
        )

        buttonSpin.setOnClickListener { spin() }
        buttonDate.setOnClickListener { pickDate() }
        buttonLink.setOnClickListener { openDiplomatie() }

        loadSaved()
        refreshDisplay()
    }

    override fun onResume() {
        super.onResume()
        handler.post(countdownRunnable)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(countdownRunnable)
    }

    private fun spin() {
        val selected = spinnerContinent.selectedItem as String
        val pool = if (selected == "Tous les continents") {
            Destinations.countries
        } else {
            Destinations.countries.filter { it.continent == selected }
        }
        if (pool.isEmpty()) return

        val country = pool[Random.nextInt(pool.size)]
        val city = country.cities[Random.nextInt(country.cities.size)]

        currentCountry = country
        currentCity = city
        save()
        refreshDisplay()
    }

    private fun pickDate() {
        val cal = Calendar.getInstance()
        if (departureMillis > 0L) cal.timeInMillis = departureMillis

        DatePickerDialog(
            this,
            { _, year, month, day ->
                val c = Calendar.getInstance()
                c.set(year, month, day, 0, 0, 0)
                c.set(Calendar.MILLISECOND, 0)
                departureMillis = c.timeInMillis
                save()
                refreshDisplay()
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun openDiplomatie() {
        val country = currentCountry ?: return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(country.diplomatieUrl))
        startActivity(intent)
    }

    private fun refreshDisplay() {
        val country = currentCountry
        if (country == null) {
            textCountry.text = "Pays : lance la roulette !"
            textCity.text = "Ville : —"
            buttonLink.isEnabled = false
        } else {
            textCountry.text = "Pays : ${country.name} (${country.continent})"
            textCity.text = "Ville : ${currentCity ?: "—"}"
            buttonLink.isEnabled = true
        }

        if (departureMillis > 0L) {
            val c = Calendar.getInstance()
            c.timeInMillis = departureMillis
            buttonDate.text = String.format(
                Locale.FRANCE,
                "Départ : %02d/%02d/%d",
                c.get(Calendar.DAY_OF_MONTH),
                c.get(Calendar.MONTH) + 1,
                c.get(Calendar.YEAR)
            )
        } else {
            buttonDate.text = "Choisir la date de départ"
        }

        updateCountdown()
    }

    private fun updateCountdown() {
        if (departureMillis <= 0L) {
            textCountdown.text = "Compte à rebours : choisis une date"
            return
        }
        val remaining = departureMillis - System.currentTimeMillis()
        if (remaining <= 0L) {
            textCountdown.text = "C'est le jour du départ ! ✈️"
            return
        }
        val totalSeconds = remaining / 1000
        val days = totalSeconds / 86400
        val hours = (totalSeconds % 86400) / 3600
        val minutes = (totalSeconds % 3600) / 60
        val seconds = totalSeconds % 60
        textCountdown.text = String.format(
            Locale.FRANCE,
            "Départ dans %d j %02d h %02d min %02d s",
            days, hours, minutes, seconds
        )
    }

    private fun save() {
        getSharedPreferences(PREFS, MODE_PRIVATE).edit()
            .putString(KEY_COUNTRY, currentCountry?.name)
            .putString(KEY_CITY, currentCity)
            .putLong(KEY_DATE, departureMillis)
            .apply()
    }

    private fun loadSaved() {
        val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
        val countryName = prefs.getString(KEY_COUNTRY, null)
        currentCountry = Destinations.countries.firstOrNull { it.name == countryName }
        currentCity = prefs.getString(KEY_CITY, null)
        departureMillis = prefs.getLong(KEY_DATE, 0L)
    }

    companion object {
        private const val PREFS = "voyage_prefs"
        private const val KEY_COUNTRY = "country"
        private const val KEY_CITY = "city"
        private const val KEY_DATE = "departure"
    }
}
