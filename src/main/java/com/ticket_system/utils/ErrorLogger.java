package com.ticket_system.utils;



import java.io.FileWriter;
import java.io.IOException;

public class ErrorLogger {

    public static void logError(String message) {

        try {

            FileWriter writer = new FileWriter("error.log", true);

            writer.write(message + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Unable to write log file");
        }
    }
}