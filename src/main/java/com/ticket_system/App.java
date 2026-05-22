package com.ticket_system;

/**
 * Hello world!
 *
 */

import java.util.Scanner;

import com.ticket_system.exceptions.InvalidDataException;
import com.ticket_system.models.Ticket;
import com.ticket_system.models.User;
import com.ticket_system.services.TicketService;
import com.ticket_system.utils.ErrorLogger;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicketService service = new TicketService();

        int choice;

        do {

            System.out.println("\n===== Ticket Management System =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. List Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter Ticket ID : ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Ticket Title : ");
                        String title = sc.nextLine();

                        if (title.isEmpty()) {

                            throw new InvalidDataException("Title cannot be empty");
                        }

                        System.out.print("Enter User Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter User Age : ");
                        int age = sc.nextInt();

                        if (age < 18) {

                            throw new InvalidDataException("Age must be 18 or above");
                        }

                        User user = new User(name, age);

                        Ticket ticket = new Ticket(id, title, user);

                        service.addTicket(ticket);

                    } catch (InvalidDataException e) {

                        System.out.println("Error : " + e.getMessage());

                        ErrorLogger.logError(e.getMessage());
                    }

                    break;

                case 2:

                    service.displayTickets();

                    break;

                case 3:

                    System.out.println("Application Closed");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        sc.close();
    }
}