package com.voyage.app

import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val texte = TextView(this)
        texte.text = "Bienvenue dans Voyage ✈️"
        texte.textSize = 24f
        texte.gravity = Gravity.CENTER

        setContentView(texte)
    }
}
