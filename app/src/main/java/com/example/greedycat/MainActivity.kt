package com.example.greedycat

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.*
import android.view.ViewGroup
import org.json.JSONArray
import org.json.JSONObject

class MainActivity : Activity() {
    private val names = arrayOf("Option 1","Option 2","Option 3","Option 4","Option 5","Option 6","Option 7","Option 8")
    private val prefs by lazy { getSharedPreferences("rounds", MODE_PRIVATE) }
    private lateinit var stats: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding(24,28,24,24)
            setBackgroundColor(0xFF101827.toInt())
        }
        fun text(s:String, size:Float=16f) = TextView(this).apply {
            this.text=s; textSize=size; setTextColor(0xFFFFFFFF.toInt()); setPadding(0,8,0,8)
        }
        layout.addView(text("Greedy Cat Assistant",24f))
        layout.addView(text("Track outcomes and calculate historical frequencies. This does not predict random server results."))
        val launch = Button(this).apply { text="Enable floating overlay"; setOnClickListener {
            if (!Settings.canDrawOverlays(this@MainActivity)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            } else startService(Intent(this@MainActivity, OverlayService::class.java))
        }}
        layout.addView(launch)
        layout.addView(text("Record the outcome you actually saw:"))
        val grid = GridLayout(this).apply { columnCount=2 }
        names.forEachIndexed { i,n ->
            grid.addView(Button(this).apply {
                text=n
                setOnClickListener { addResult(i); refresh() }
            }, ViewGroup.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT).apply { width=0 })
        }
        layout.addView(grid)
        stats = text("",14f); layout.addView(stats)
        layout.addView(Button(this).apply { text="Undo last result"; setOnClickListener {
            val a=load(); if(a.length()>0) { a.remove(a.length()-1); save(a); refresh() }
        }})
        layout.addView(Button(this).apply { text="Clear history"; setOnClickListener {
            prefs.edit().remove("data").apply(); refresh()
        }})
        setContentView(ScrollView(this).apply { addView(layout) })
        refresh()
    }
    private fun load(): JSONArray = try { JSONArray(prefs.getString("data","[]")) } catch (_:Exception) { JSONArray() }
    private fun save(a:JSONArray) { prefs.edit().putString("data",a.toString()).apply() }
    private fun addResult(i:Int) { val a=load(); a.put(i); save(a) }
    private fun refresh() {
        val a=load(); val counts=IntArray(8); for(i in 0 until a.length()) { val v=a.optInt(i,-1); if(v in 0..7) counts[v]++ }
        val total=counts.sum()
        val report=buildString {
            append("Recorded rounds: $total\nHistorical frequency (not next-round odds):\n")
            counts.forEachIndexed { i,c -> append("${names[i]}: $c (${if(total==0) 0 else c*100/total}%)\n") }
        }
        stats.text=report
        OverlayService.latestReport=report
    }
}
