package com.example.clicker

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {
    private var count = 0
    private lateinit var counter: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(24), dp(24), dp(24), dp(24))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(23, 105, 224), Color.rgb(22, 143, 203), Color.rgb(32, 214, 197))
            )
        }

        counter = TextView(this).apply {
            text = "0"
            textSize = 42f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            gravity = Gravity.CENTER
        }
        root.addView(counter, LinearLayout.LayoutParams(-1, dp(72)))

        val clickButton = Button(this).apply {
            text = "CLICK!"
            textSize = 22f
            isAllCaps = false
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.rgb(239, 48, 56))
            }
            stateListAnimator = null
            setOnClickListener {
                count += 1
                counter.text = count.toString()
            }
            contentDescription = "Увеличить счётчик"
        }
        root.addView(clickButton, LinearLayout.LayoutParams(dp(190), dp(190)).apply {
            gravity = Gravity.CENTER
            topMargin = dp(12)
        })

        window.statusBarColor = Color.rgb(7, 91, 154)
        window.navigationBarColor = Color.rgb(8, 127, 145)
        window.decorView.systemUiVisibility = 0
        setContentView(root)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
