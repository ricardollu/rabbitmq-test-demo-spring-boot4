package com.demo

import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class ThirdTest : BaseTest() {

    @Test
    fun test1() {
        println("=== ThirdTest.test1 running ===")
        assertTrue(true)
    }

    @Test
    fun test2() {
        println("=== ThirdTest.test2 running ===")
        assertTrue(true)
    }
}