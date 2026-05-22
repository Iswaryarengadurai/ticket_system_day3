package com.ticket_system.services;



import java.util.ArrayList;

import com.ticket_system.models.Ticket;

public class TicketService {

    private ArrayList<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket) {

        tickets.add(ticket);

        System.out.println("Ticket Added Successfully");
    }

    public void displayTickets() {

        if (tickets.isEmpty()) {

            System.out.println("No Tickets Available");
            return;
        }

        for (Ticket ticket : tickets) {

            System.out.println(ticket);
        }
    }
}