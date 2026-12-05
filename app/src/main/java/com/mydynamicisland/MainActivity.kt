
package com.mydynamicisland

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(8, 12, 25)
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(20), dp(35), dp(20), dp(20))
            setBackgroundColor(Color.rgb(8, 12, 25))
        }

        val heading = text(
            "My Dynamic Island",
            25f,
            Color.WHITE
        )
        heading.typeface = Typeface.DEFAULT_BOLD

        root.addView(
            heading,
            LinearLayout.LayoutParams(-1, dp(65))
        )

        val subtitle = text(
            "iPhone 17 Pro Style",
            14f,
            Color.LTGRAY
        )
        root.addView(subtitle)

        val island = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(12), dp(18), dp(12))
            background = rounded(Color.BLACK, 40)
        }

        val status = text("📶", 22f, Color.WHITE)
        island.addView(status)

        val message = text(
            "No Internet Connection",
            14f,
            Color.WHITE
        )
        message.typeface = Typeface.DEFAULT_BOLD

        island.addView(
            message,
            LinearLayout.LayoutParams(0, dp(42), 1f)
        )

        val islandParams = LinearLayout.LayoutParams(
            -1, dp(65)
        )
        islandParams.setMargins(0, dp(45), 0, dp(30))
        root.addView(island, islandParams)

        val music = text(
            "🎵  Music Player",
            19f,
            Color.WHITE
        )
        music.background = rounded(
            Color.rgb(30, 35, 55), 25
        )

        root.addView(
            music,
            LinearLayout.LayoutParams(-1, dp(75))
        )

        val notification = text(
            "💬  App Notifications",
            19f,
            Color.WHITE
        )
        notification.background = rounded(
            Color.rgb(30, 35, 55), 25
        )

        val notificationParams =
            LinearLayout.LayoutParams(-1, dp(75))
        notificationParams.setMargins(0, dp(15), 0, 0)

        root.addView(notification, notificationParams)

        val expand = text(
            "Touch Island to Expand",
            16f,
            Color.WHITE
        )

        expand.setPadding(0, dp(35), 0, dp(20))
        root.addView(expand)

        island.setOnClickListener {
            message.text =
                if (message.text == "No Internet Connection")
                    "My Dynamic Island ✨"
                else
                    "No Internet Connection"
        }

        setContentView(root)
    }
}
