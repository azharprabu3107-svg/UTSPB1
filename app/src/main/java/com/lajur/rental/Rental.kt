package com.lajur.rental

import java.util.Locale

enum class Type { MOBIL, MOTOR }

data class Vehicle(val id: Int, val name: String, val type: Type, val plate: String,
                   val specs: String, val pricePerDay: Long)

object Fleet {
    val all = listOf(
        Vehicle(1, "Toyota Avanza", Type.MOBIL, "B 1284 LJR", "7 kursi · Manual · Bensin", 350_000),
        Vehicle(2, "Honda Brio", Type.MOBIL, "B 2041 LJR", "5 kursi · Otomatis · Bensin", 300_000),
        Vehicle(3, "Toyota Innova", Type.MOBIL, "B 1977 LJR", "7 kursi · Otomatis · Diesel", 550_000),
        Vehicle(4, "Honda Vario 160", Type.MOTOR, "B 3310 LJR", "Matik · 2 helm", 90_000),
        Vehicle(5, "Yamaha NMAX", Type.MOTOR, "B 4725 LJR", "Matik · 2 helm", 130_000)
    )
    fun find(id: Int) = all.firstOrNull { it.id == id }
    fun filter(type: Type?) = all.filter { type == null || it.type == type }
}

// Sewa 7 hari atau lebih mendapat diskon 10%.
fun rentalTotal(pricePerDay: Long, days: Int): Long {
    val gross = pricePerDay * days
    return if (days >= 7) gross * 90 / 100 else gross
}

fun rupiah(v: Long) = "Rp " + String.format(Locale.US, "%,d", v).replace(',', '.')

fun validateBooking(name: String, phone: String): String? = when {
    name.isBlank() -> "Nama wajib diisi"
    !phone.matches(Regex("08\\d{8,11}")) -> "Nomor HP diawali 08, 10-13 angka"
    else -> null
}
