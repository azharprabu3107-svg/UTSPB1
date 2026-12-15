package com.lajur.rental

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.*
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RentalUiTest {
    @Test fun filterMotorMenyembunyikanMobil() {
        ActivityScenario.launch(MainActivity::class.java).use {
            onView(withId(R.id.motor)).perform(click())
            onView(withText("Toyota Avanza")).check(doesNotExist())
        }
    }
    @Test fun tambahHariMengubahTotal() {
        ActivityScenario.launch(MainActivity::class.java).use {
            onView(withText("Toyota Avanza")).perform(click())
            onView(withId(R.id.plus)).perform(click())
            onView(withId(R.id.total)).check(matches(withText("Rp 700.000")))
        }
    }
}
