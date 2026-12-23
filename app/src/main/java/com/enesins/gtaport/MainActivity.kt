package com.enesins.gtaport

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val blue = 0xFF19A7FF.toInt()
    private val dark = 0xFF101722.toInt()
    private val buttons = listOf("ATEŞ", "NİŞAN", "ZIPLA", "KOŞ", "EĞİL", "HARİTA", "MENÜ")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = 5894 or 1024 or 512
        showHome()
    }
    private fun base(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
        setPadding(22, 18, 22, 18); setBackgroundColor(dark)
    }
    private fun btn(label: String, action: () -> Unit): Button =
        Button(this).apply { text = label; setOnClickListener { action() } }
    private fun showHome() {
        val root = base()
        root.addView(TextView(this).apply {
            text = "ENESINS GTA PORT"; textSize = 30f; setTextColor(blue); gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "Mobil kontrol arayüzü"; textSize = 16f; setTextColor(-1); gravity = Gravity.CENTER
        })
        root.addView(btn("OYUN DOSYALARINI SEÇ", ::pickFolder))
        root.addView(btn("KONTROL EKRANINI AÇ", ::showControls))
        root.addView(TextView(this).apply {
            text = "Not: Bu uygulama GTA V motorunu içermez. Seçilen klasörü yalnızca erişim izniyle açar."
            setTextColor(0xFFB8C4D3.toInt()); gravity = Gravity.CENTER; textSize = 12f
        })
        setContentView(root)
    }
    private fun pickFolder() {
        val i = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE)
        startActivityForResult(i, 100)
    }
    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            Toast.makeText(this, "Klasör erişimi seçildi.", Toast.LENGTH_LONG).show()
        }
    }
    private fun showControls() {
        val root = base()
        root.orientation = LinearLayout.VERTICAL
        root.addView(TextView(this).apply {
            text = "KONTROL PANELİ  •  Kamera için sağ alanı kaydır"
            setTextColor(blue); textSize = 18f; gravity = Gravity.CENTER
        })
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER; weightSum = 3f }
        val left = FrameLayout(this).apply { setBackgroundColor(0xFF1C2938.toInt()) }
        val joy = TextView(this).apply {
            text = "HAREKET\nJOYSTICK"; gravity = Gravity.CENTER; textSize = 16f
            setTextColor(-1); setBackgroundColor(0xFF34516B.toInt())
        }
        left.addView(joy, FrameLayout.LayoutParams(220, 220, Gravity.CENTER))
        row.addView(left, LinearLayout.LayoutParams(0, 0, 1f).apply { height = 0; weight = 1f })
        val center = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER }
        center.addView(btn("GAZ") {})
        center.addView(btn("FREN") {})
        center.addView(btn("EL FRENİ") {})
        row.addView(center, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f))
        val right = FrameLayout(this).apply { setBackgroundColor(0xFF1C2938.toInt()) }
        val camera = TextView(this).apply {
            text = "KAMERA\nALANI\n(SÜRÜKLE)"; gravity = Gravity.CENTER; setTextColor(-1); textSize = 18f
        }
        right.addView(camera, FrameLayout.LayoutParams(-1, -1))
        var sx = 0f; var sy = 0f
        right.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> { sx = e.x; sy = e.y; true }
                MotionEvent.ACTION_MOVE -> { true }
                MotionEvent.ACTION_UP -> { true }
                else -> true
            }
        }
        row.addView(right, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f))
        root.addView(row, LinearLayout.LayoutParams(-1, 0, 1f))
        val actions = LinearLayout(this).apply { gravity = Gravity.CENTER; orientation = LinearLayout.HORIZONTAL }
        buttons.forEach { name -> actions.addView(Button(this).apply { text = name; textSize = 10f }) }
        root.addView(actions)
        root.addView(btn("ANA MENÜ", ::showHome))
        setContentView(root)
    }
}
