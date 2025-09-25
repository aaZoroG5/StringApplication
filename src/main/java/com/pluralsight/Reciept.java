package com.pluralsight;

public class Reciept {

    public static void main(String[] args) {

        String item = "Hershey";
        double itemPrice = 1.50;
        int quantity = 4;
        double total;  //Remember to put the larger data type
        total = quantity * itemPrice;
        System.out.println("You bought " + quantity + " " + item + " for " + total);

    }

}
