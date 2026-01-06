package com.demo

import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class SecondTest : BaseTest() {

    @Test
    fun test1() {
        println("=== SecondTest.test1 running ===")
        assertTrue(true)
    }

    @Test
    fun test2() {
        println("=== SecondTest.test2 running ===")
        assertTrue(true)
    }
}