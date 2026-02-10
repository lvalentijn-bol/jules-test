package com.example.kmp

import kotlin.test.Test
import kotlin.test.assertTrue

class GreetingTest {
    @Test
    fun testGreeting() {
        assertTrue(Greeting().greet().startsWith("Hello, "))
    }
}
