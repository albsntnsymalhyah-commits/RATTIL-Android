package com.rattil.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val background = Color.rgb(16, 27, 50)
        val gold = Color.rgb(216, 183, 106)
        val white = Color.WHITE

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(background)
        }

        val logo = TextView(this).apply {
            text = "رَتِّل"
            textSize = 42f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "رفيقك مع القرآن"
            textSize = 18f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        val message = TextView(this).apply {
            text = "ابدأ رحلتك مع كتاب الله\n\nأضف ويدجت رَتِّل إلى شاشتك الرئيسية\nلتظهر لك آية قرآنية باستمرار."
            textSize = 17f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(10, 40, 10, 40)
        }

        val button = TextView(this).apply {
            text = "رَتِّل | رفيقك مع القرآن"
            textSize = 16f
            setTextColor(background)
            gravity = Gravity.CENTER
            setPadding(24, 16, 24, 16)
            setBackgroundColor(gold)
        }

        layout.addView(logo)
        layout.addView(subtitle)
        layout.addView(message)
        layout.addView(button)

        setContentView(layout)
    }
}
