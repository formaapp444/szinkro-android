
package hu.szinkro.app

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val bg = Color.rgb(8, 13, 30)
    private val panel = Color.rgb(20, 29, 55)
    private val cyan = Color.rgb(0, 220, 255)
    private val white = Color.WHITE
    private val muted = Color.rgb(170, 185, 210)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 50, 24, 24)
            setBackgroundColor(bg)
        }

        val logo = TextView(this).apply {
            text = "SZINKRO"
            textSize = 36f
            letterSpacing = 0.08f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        root.addView(logo, matchWrap())

        val subtitle = TextView(this).apply {
            text = "JÁTÉK FORDÍTÓ ÉS TOLMÁCS"
            textSize = 13f
            letterSpacing = 0.12f
            setTextColor(cyan)
            gravity = Gravity.CENTER
        }

        root.addView(subtitle, matchWrap())

        val intro = TextView(this).apply {
            text = "Érts minden párbeszédet.\nNe maradj le egyetlen küldetésről sem."
            textSize = 17f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 35)
        }

        root.addView(intro, matchWrap())

        val status = TextView(this).apply {
            text = "A SZINKRO készen áll!"
            textSize = 16f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(16, 20, 16, 20)
            setBackgroundColor(panel)
        }

        root.addView(status, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 75
        ))

        val camera = makeButton("📷  KAMERÁS FELIRATFORDÍTÁS")
        root.addView(camera, buttonParams())

        camera.setOnClickListener {
            status.text = "A kamerás fordító hamarosan érkezik!"
        }

        val voice = makeButton("🎙  ÉLŐ BESZÉDFORDÍTÁS")
        root.addView(voice, buttonParams())

        voice.setOnClickListener {
            status.text = "A magyar hangos tolmács hamarosan érkezik!"
        }

        val footer = TextView(this).apply {
            text = "100% INGYENES TECHNOLÓGIÁKRA TERVEZVE"
            textSize = 11f
            letterSpacing = 0.08f
            setTextColor(muted)
            gravity = Gravity.CENTER
        }

        root.addView(footer, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 70
        ))

        setContentView(root)
    }

    private fun makeButton(label: String) =
        Button(this).apply {
            text = label
            textSize = 13f
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(Color.rgb(34, 65, 105))
        }

    private fun matchWrap() =
        LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

    private fun buttonParams() =
        LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 60
        ).apply {
            topMargin = 15
        }
}
