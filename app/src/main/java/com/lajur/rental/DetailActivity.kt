package com.lajur.rental

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    private var days = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        val v = Fleet.find(intent.getIntExtra("id", -1)) ?: return finish()
        days = savedInstanceState?.getInt("days") ?: 1
        findViewById<TextView>(R.id.name).text = v.name
        findViewById<TextView>(R.id.plate).text = v.plate
        findViewById<TextView>(R.id.specs).text = v.specs
        val count = findViewById<TextView>(R.id.days)
        val total = findViewById<TextView>(R.id.total)

        fun update() {
            count.text = "$days hari"
            total.text = rupiah(rentalTotal(v.pricePerDay, days))
            total.alpha = 0.3f
            total.animate().alpha(1f).setDuration(200).start()
        }
        update()
        findViewById<Button>(R.id.minus).setOnClickListener { if (days > 1) { days--; update() } }
        findViewById<Button>(R.id.plus).setOnClickListener { if (days < 30) { days++; update() } }
        findViewById<Button>(R.id.book).setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java)
                .putExtra("id", v.id).putExtra("days", days))
        }
        findViewById<Button>(R.id.share).setOnClickListener {
            val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,
                "${v.name} di Lajur, ${rupiah(v.pricePerDay)} per hari.")
            startActivity(Intent.createChooser(send, "Bagikan"))
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("days", days)
        super.onSaveInstanceState(outState)
    }
}
