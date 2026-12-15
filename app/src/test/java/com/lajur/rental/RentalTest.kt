package com.lajur.rental

import org.junit.Assert.*
import org.junit.Test

class RentalTest {
    @Test fun totalTanpaDiskon() = assertEquals(2_100_000L, rentalTotal(350_000, 6))
    @Test fun diskonTujuhHari() = assertEquals(2_205_000L, rentalTotal(350_000, 7))
    @Test fun filterMotor() = assertTrue(Fleet.filter(Type.MOTOR).all { it.type == Type.MOTOR })
    @Test fun validasi() {
        assertNotNull(validateBooking("", "081234567890"))
        assertNotNull(validateBooking("Budi", "12345"))
        assertNull(validateBooking("Budi", "081234567890"))
    }
}
