package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ElectricityBillTest {

    ElectricityBill eb = new ElectricityBill();

    @Test
    public void testBelow100Units() {
        assertEquals(150.0, eb.calculateBill(100));
    }

    @Test
    public void testBetween100And300Units() {
        assertEquals(400.0, eb.calculateBill(200));
    }

    @Test
    public void testAbove300Units() {
        assertEquals(850.0, eb.calculateBill(350));
    }

    @Test
    public void testZeroUnits() {
        assertEquals(0.0, eb.calculateBill(0));
    }
}