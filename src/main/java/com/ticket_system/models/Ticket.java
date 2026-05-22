package com.ticket_system.models;



public class Ticket {

    private int ticketId;
    private String title;
    private User user;

    public Ticket(int ticketId, String title, User user) {
        this.ticketId = ticketId;
        this.title = title;
        this.user = user;
    }

    @Override
    public String toString() {

        return "\nTicket ID : " + ticketId +
               "\nTitle     : " + title +
               "\nUser      : " + user +
               "\n-----------------------";
    }
}