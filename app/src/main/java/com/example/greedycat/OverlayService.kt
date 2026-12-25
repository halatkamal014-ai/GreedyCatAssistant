package com.example.greedycat

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.*
import android.widget.TextView

class OverlayService : Service() {
    private var window: WindowManager? = null
    private var view: View? = null
    companion object { @Volatile var latestReport = "No outcomes recorded yet." }
    override fun onCreate() {
        super.onCreate()
        window = getSystemService(WINDOW_SERVICE) as WindowManager
        val panel = TextView(this).apply {
            text = "CAT STATS\nTap to refresh"
            setTextColor(0xFFFFFFFF.toInt()); setBackgroundColor(0xEE172033.toInt())
            textSize=13f; setPadding(18,14,18,14)
            setOnClickListener { text = "CAT STATS\n$latestReport" }
        }
        val type = if (android.os.Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else WindowManager.LayoutParams.TYPE_PHONE
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity=Gravity.TOP or Gravity.END; x=16; y=180 }
        view=panel
        window?.addView(panel,params)
    }
    override fun onDestroy() { view?.let { window?.removeView(it) }; view=null; super.onDestroy() }
    override fun onBind(intent: Intent?): IBinder? = null
}
