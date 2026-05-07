package com.example;

public class ElectricityBill {

    public double calculateBill(int units) {

        double bill = 0;

        if (units <= 100) {
            bill = units * 1.5;
        }
        else if (units <= 300) {
            bill = (100 * 1.5) + ((units - 100) * 2.5);
        }
        else {
            bill = (100 * 1.5) + (200 * 2.5) + ((units - 300) * 4);
        }

        return bill;
    }

    public static void main(String[] args) {

        ElectricityBill eb = new ElectricityBill();

        int units = 350;

        double amount = eb.calculateBill(units);

        System.out.println("Units Consumed: " + units);
        System.out.println("Electricity Bill: ₹" + amount);
    }
}