package com.lajur.rental

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButtonToggleGroup

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val filter = findViewById<MaterialButtonToggleGroup>(R.id.filter)
        filter.addOnButtonCheckedListener { _, id, checked ->
            if (checked) show(when (id) {
                R.id.car -> Type.MOBIL
                R.id.motor -> Type.MOTOR
                else -> null
            })
        }
        show(null)
    }

    private fun show(type: Type?) {
        Log.d("Lajur", "Filter: ${type ?: "SEMUA"}")
        val list = findViewById<LinearLayout>(R.id.list)
        list.removeAllViews()
        Fleet.filter(type).forEach { v ->
            val row = LayoutInflater.from(this).inflate(R.layout.item_vehicle, list, false)
            row.findViewById<TextView>(R.id.name).text = v.name
            row.findViewById<TextView>(R.id.specs).text = v.specs
            row.findViewById<TextView>(R.id.plate).text = v.plate
            row.findViewById<TextView>(R.id.price).text = "${rupiah(v.pricePerDay)} / hari"
            row.setOnClickListener {
                startActivity(Intent(this, DetailActivity::class.java).putExtra("id", v.id))
            }
            list.addView(row)
        }
    }
}
