
package com.algerialive.pro

import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val black = Color.rgb(15, 15, 15)
        val red = Color.rgb(210, 0, 0)
        val gold = Color.rgb(212, 175, 55)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 40, 24, 24)
            setBackgroundColor(black)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
        }

        fun addText(
            value: String,
            size: Float,
            color: Int
        ) {
            val view = TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 16, 8, 16)
            }
            content.addView(view)
        }

        fun addButton(value: String) {
            val button = Button(this).apply {
                text = value
                textSize = 17f
                setTextColor(Color.WHITE)
                setBackgroundColor(red)
                isAllCaps = false
            }
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                58
            )
            params.setMargins(0, 10, 0, 10)
            content.addView(button, params)
        }

        addText("🇩🇿 ALGERIA LIVE PRO", 27f, gold)
        addText("عالمك المباشر", 20f, Color.WHITE)
        addText("LIVE • FRIENDS • VOICE ROOMS", 13f, gold)

        addText("البث المباشر الآن", 22f, Color.WHITE)
        addText("اكتشف البثوث وتواصل مع أصدقائك", 15f, gold)

        addButton("🔴 ابدأ البث المباشر")
        addButton("🎙️ الغرف الصوتية")
        addButton("🎁 الهدايا والعملات")
        addButton("💬 الرسائل")
        addButton("👤 ملفي الشخصي")

        addText("مرحباً بك في ALGERIA LIVE PRO", 16f, gold)
        addText("قريباً: مجتمع جزائري يجمعنا", 14f, Color.WHITE)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }
}
