
package com.appsecure

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val navy = Color.rgb(12, 20, 38)
    private val card = Color.rgb(27, 37, 57)
    private val white = Color.WHITE
    private val muted = Color.LTGRAY

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = navy
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 20)
            setBackgroundColor(navy)
        }

        fun text(value: String, size: Float, color: Int): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
            }
        }

        root.addView(text("APP SECURE", 27f, white))
        root.addView(text("Your Family. Your Safety.", 14f, muted))

        val space = TextView(this).apply { text = "\n" }
        root.addView(space)

        root.addView(text("Connected Devices", 20f, white))

        val device = TextView(this).apply {
            text = "Device 01     •     Connected\nDevice status: Ready"
            textSize = 15f
            setTextColor(white)
            setPadding(18, 18, 18, 18)
            setBackgroundColor(card)
        }
        root.addView(device)

        root.addView(text("\nSafety Dashboard", 20f, white))

        val features = listOf(
            "Screen Time", "App Usage",
            "Website Control", "Screen",
            "Camera", "Location",
            "Device Status", "Emergency / SOS"
        )

        for (feature in features) {
            val item = TextView(this).apply {
                text = "   $feature                         ›"
                textSize = 17f
                setTextColor(white)
                setPadding(16, 17, 12, 17)
                setBackgroundColor(card)
            }

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 5, 0, 5)
            root.addView(item, params)
        }

        setContentView(root)
    }
}
