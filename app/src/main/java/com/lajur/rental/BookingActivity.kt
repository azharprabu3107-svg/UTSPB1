package com.lajur.rental

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class BookingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)
        val v = Fleet.find(intent.getIntExtra("id", -1)) ?: return finish()
        val days = intent.getIntExtra("days", 1)
        val total = rupiah(rentalTotal(v.pricePerDay, days))
        findViewById<TextView>(R.id.summary).text = "${v.name}\n$days hari · $total"
        val name = findViewById<EditText>(R.id.inputName)
        val phone = findViewById<EditText>(R.id.inputPhone)

        findViewById<Button>(R.id.map).setOnClickListener {
            // Implicit intent ke aplikasi peta
            try {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Stasiun+Gambir+Jakarta")))
            } catch (e: ActivityNotFoundException) {
                Log.e("Lajur", "Tidak ada aplikasi peta", e)
                Toast.makeText(this, "Pasang aplikasi peta dulu", Toast.LENGTH_SHORT).show()
            }
        }
        findViewById<Button>(R.id.confirm).setOnClickListener {
            val error = validateBooking(name.text.toString(), phone.text.toString())
            if (error != null) {
                val field = if (name.text.isBlank()) name else phone
                field.error = error
                field.requestFocus()
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Pesan ${v.name}?")
                    .setMessage("$days hari, total $total")
                    .setNegativeButton("Batal", null)
                    .setPositiveButton("Pesan") { _, _ ->
                        Toast.makeText(this, "Pesanan ${v.plate} tercatat", Toast.LENGTH_LONG).show()
                        startActivity(Intent(this, MainActivity::class.java)
                            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
                    }.show()
            }
        }
    }
}
