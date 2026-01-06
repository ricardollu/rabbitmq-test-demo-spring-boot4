package com.demo

import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class FirstTest : BaseTest() {

    @Test
    fun test1() {
        println("=== FirstTest.test1 running ===")
        assertTrue(true)
    }

    @Test
    fun test2() {
        println("=== FirstTest.test2 running ===")
        assertTrue(true)
    }
}