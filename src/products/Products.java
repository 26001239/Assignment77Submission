/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package products;

import java.util.Scanner;

public class Products {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");

        String option = input.nextLine();

        if (option.equals("1")) {

            // Display Menu
            System.out.println();
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new product.");
            System.out.println("(2) Search for a product.");
            System.out.println("(3) Update a product.");
            System.out.println("(4) Delete a product.");
            System.out.println("(5) Print report.");
            System.out.println("(6) Exit Application.");

            System.out.print("\nEnter your choice: ");
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Capture a new product selected.");
            } 
            else if (choice == 2) {
                System.out.println("Search for a product selected.");
            } 
            else if (choice == 3) {
                System.out.println("Update a product selected.");
            } 
            else if (choice == 4) {
                System.out.println("Delete a product selected.");
            } 
            else if (choice == 5) {
                System.out.println("Print report selected.");
            } 
            else if (choice == 6) {
                System.out.println("Exiting Application...");
            } 
            else {
                System.out.println("Invalid option.");
            }

        } 
        else {
            System.out.println("Application Closed.");
        }

        input.close();
    }
}
