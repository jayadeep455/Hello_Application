package org.example;

public class uc7_helloapp {
    public static void main(String[] args) {

        // Check if no arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Join all names with comma
            String names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        }
    }
}
