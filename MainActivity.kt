package com.nexusvpn.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private var demoConnected = false

    private val bg = Color.rgb(15, 19, 29)
    private val panel = Color.rgb(29, 36, 52)
    private val green = Color.rgb(55, 218, 157)
    private val muted = Color.rgb(160, 170, 188)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER
        }
    }

    private fun render() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 42, 28, 28)
            setBackgroundColor(bg)
        }

        page.addView(text("◈  NEXUS VPN", 25f, white, true), matchWrap())
        page.addView(text("PRIVATE CONNECTION", 11f, muted), matchWrap().apply {
            topMargin = 8
            bottomMargin = 48
        })

        page.addView(text(
            if (demoConnected) "ДЕМО-РЕЖИМ ВКЛЮЧЁН" else "НЕ ПОДКЛЮЧЕНО",
            16f,
            if (demoConnected) green else muted,
            true
        ), matchWrap())

        val connectButton = Button(this).apply {
            text = if (demoConnected) "ОТКЛЮЧИТЬ ДЕМО" else "ТЕСТ ИНТЕРФЕЙСА"
            setTextColor(bg)
            setBackgroundColor(green)
            isAllCaps = false
            textSize = 16f
            setOnClickListener {
                demoConnected = !demoConnected
                render()
            }
        }
        page.addView(connectButton, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 58
        ).apply {
            topMargin = 30
            bottomMargin = 24
        })

        page.addView(text(
            "Это демонстрация интерфейса. VPN-туннель пока не создаётся и интернет-трафик не перенаправляется.",
            13f, muted
        ), matchWrap().apply { bottomMargin = 36 })

        page.addView(infoCard("СЕРВЕР", "Германия  •  планируется"), matchWrap().apply {
            bottomMargin = 12
        })
        page.addView(infoCard("ПРОТОКОЛ", "WireGuard  •  будет подключён позже"), matchWrap())
        page.addView(View(this), LinearLayout.LayoutParams(1, 0, 1f))
        page.addView(text("NEXUS VPN  •  VERSION 1.0", 10f, muted), matchWrap())

        setContentView(page)
    }

    private fun infoCard(label: String, value: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 16, 18, 16)
            setBackgroundColor(panel)
            addView(text(label, 10f, muted, true), matchWrap())
            addView(text(value, 15f, white, true), matchWrap().apply { topMargin = 7 })
        }
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )
}
