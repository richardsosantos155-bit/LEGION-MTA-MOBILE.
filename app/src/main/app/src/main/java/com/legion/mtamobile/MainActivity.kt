package com.legion.mtamobile

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMenu()
    }

    private fun showMenu() {
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(12, 12, 12))
        }

        val title = TextView(this).apply {
            text = "LEGION MTA MOBILE"
            textSize = 25f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
        }

        content.addView(title)

        addMenuButton("PERSONAGEM")
        addMenuButton("VEÍCULOS")
        addMenuButton("CÂMERA")
        addMenuButton("INFORMAÇÕES")
        addMenuButton("CONFIGURAÇÕES")

        setContentView(content)
    }

    private fun addMenuButton(name: String) {
        val button = Button(this).apply {
            text = name
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(150, 0, 0))
            setOnClickListener {
                showSection(name)
            }
        }

        content.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            ).apply {
                setMargins(0, 10, 0, 10)
            }
        )
    }

    private fun showSection(name: String) {
        content.removeAllViews()

        val text = TextView(this).apply {
            text = "LEGION MTA MOBILE\n\n$name\n\nMódulo selecionado."
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        content.addView(text)
        addMenuButton("VOLTAR")
    }
}
