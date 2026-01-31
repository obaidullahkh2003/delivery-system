package com.obaidullah;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ask the user if he need to create a delivery order

        // standard delivery : 0.15 for every 1 km
        // breakable delivery : 0.30 for every 1 km + 5 extra fee

        StanderDelivery standerDelivery = new StanderDelivery(0.15, 0);
        BreakableDelivery breakableDelivery = new BreakableDelivery(0.30, 5);

        System.out.println("Welcome to the Cargo Delivery System!");
        System.out.println("do you want to create a delivery order? (yes/no)");

        Scanner input = new Scanner(System.in);
        String answer = input.nextLine();
        if (answer.equalsIgnoreCase("yes")){
            System.out.println("Please enter your name :");
            String name= input.nextLine();
            System.out.println("Please enter your address :");
            String address= input.nextLine();
            System.out.println("Please enter the distance to be covered (in km) :");
            double distance= input.nextDouble();
            input.nextLine();
            System.out.println("Please enter the delivery type (standard/breakable) :");
            String deliveryType= input.nextLine();
            Cargo cargo = new Cargo(name, address, distance, deliveryType);

            System.out.println("Delivery order created successfully!");
            System.out.println("Customer Name: " + cargo.getCustomerName());
            System.out.println("Address: " + cargo.getAddress());

            if (cargo.getDeliveryType().equalsIgnoreCase("standard")) {
                double price = standerDelivery.getPrice() * cargo.getDistance();
                System.out.println("Delivery Type: Standard");
                System.out.println("Price: " + price);
            }else {
                double price = (breakableDelivery.getPrice() * cargo.getDistance()) + breakableDelivery.getExtraFee();
                System.out.println("Delivery Type: Breakable");
                System.out.println("Price: " + price);
            }


        }else{
            System.out.println("Thank you for using the Cargo Delivery System!");
        }
    }
}