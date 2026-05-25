/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Login login = new Login();

        // ================= REGISTER =================

        System.out.println("Enter your username:");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter your South African phone number (+27...): ");
        String phone = input.nextLine();

        // Register user
        String response = login.registerUser(username, password, phone);

        // Registration message
        System.out.println(response);

        // ================= LOGIN =================

        System.out.println("\n=== User Login ===");

        System.out.print("Enter your username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter your password: ");
        String loginPassword = input.nextLine();

        // Check login
        boolean loggedIn = login.loginUser(loginUsername, loginPassword);

        // Login message
        String loginMessage = login.returnLoginStatus(loggedIn);

        System.out.println(loginMessage);

        // ================= QUICKCHAT =================

        if (loggedIn) {

            System.out.println("\nWelcome to QuickChat.");

            boolean quit = false;

            do {
                 System.out.println("\nChoose an option:");
                 System.out.println("1) Send Message");
                 System.out.println("2) Disregard Message");
                 System.out.println("3) Store Message to send later");

                String choice = input.nextLine();

                switch (choice) {

                    case "1" -> {
                        System.out.print("How many messages do you wish to enter? ");

                        int count;

                        try {
                            count = Integer.parseInt(input.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number format.");
                            break;
                        }

                        for (int i = 0; i < count; i++) {

                            System.out.println("\n--- Message " + (i + 1) + " of " + count + " ---");

                            System.out.print("Enter Recipient (+27...): ");
                            String recipient = input.nextLine();

                            System.out.print("Enter Message: ");
                            String text = input.nextLine();

                            Message msg = new Message(recipient, text);

                            // Check message length
                            String messageCheck = msg.checkMessageLength();

                            if (messageCheck.equals("Message ready to send.")) {

                                System.out.println("Message sent.");
                                System.out.println("Message ID Status: " + msg.checkMessageID());
                                System.out.println("Message Hash: " + msg.createMessageHash());

                            } else {

                                System.out.println(messageCheck);
                                i--;
                            }
                        }
                    }

                    case "2" -> System.out.println("Coming Soon.");

                    case "3" -> {
                        quit = true;
                        System.out.println("Exiting application...");
                    }

                    default -> System.out.println("Invalid option.");
                }

            } while (!quit);
        }

        input.close();
    }
}