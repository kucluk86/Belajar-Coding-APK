package com.example.aplikasipertamaku

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var hitung = 0

        val teks = TextView(this).apply {
            text = "Kamu menekan 0 kali"
            textSize = 20f
        }
        val tombol = Button(this).apply {
            text = "Tekan saya"
            setOnClickListener {
                hitung++
                teks.text = "Kamu menekan $hitung kali"
            }
        }
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            addView(teks)
            addView(tombol)
        }
        setContentView(layout)
    }
}
