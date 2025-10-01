package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for user input and store values
        System.out.print("Full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Billing Street: ");
        String billingStreet = scanner.nextLine();

        System.out.print("Billing City: ");
        String billingCity = scanner.nextLine();

        System.out.print("Billing State: ");
        String billingState = scanner.nextLine();

        System.out.print("Billing Zip: ");
        String billingZip = scanner.nextLine();

        System.out.print("Shipping Street: ");
        String shippingStreet = scanner.nextLine();

        System.out.print("Shipping City: ");
        String shippingCity = scanner.nextLine();

        //This is the shipping state input
        System.out.print("Shipping State: ");
        String shippingState = scanner.nextLine();

        System.out.print("Shipping Zip: ");
        String shippingZip = scanner.nextLine();

        StringBuilder info = new StringBuilder();


        info.append("\n").append(fullName).append("\n");
        info.append("Billing Address:\n");
        info.append(billingStreet).append("\n");
        info.append(billingCity).append(", ").append(billingState).append(" ").append(billingZip).append("\n");
        info.append("Shipping Address:\n");
        info.append(shippingStreet).append("\n");
        info.append(shippingCity).append(", ").append(shippingState).append(" ").append(shippingZip);

        // Convert StringBuilder to String for printing
        String myInfo = info.toString();
        // Display final result
        System.out.print(myInfo);



    }
}