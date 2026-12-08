
/*
DEPENDENCIES
DEPENDENCY MANAGEMENT - MAVEN, GRADLE
BUILD TOOL

* */
package com.studyassistant;

import java.util.Scanner;

class Main{
    static void main() {
        Scanner obj = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("\t\t AI STUDY ASSISTANT");
        System.out.println("====================================");
        boolean running = true;
        while(running){
            System.out.println("\t\t==== MAIN MENU ====");
            System.out.println("1. Register (if you are new");
            System.out.println("2. Login (welcome back");
            System.out.println("3. Exit");

            System.out.print("Enter your choice:");
            int choice = obj.nextInt();
             switch (choice) {
                 case 1 -> {
                     System.out.println("Registration module ");
                 }
                 case 2 -> {
                     System.out.println("Login module coming soon");
                 }
                 case 3 -> {
                     System.out.println("Thank you for using AI Study Assistant");
                     running = false;
                 }
                 default -> {
                     System.out.println("Invalid choice. Please try again.");
                 }
             }
        }
        obj.close();
    }
}
