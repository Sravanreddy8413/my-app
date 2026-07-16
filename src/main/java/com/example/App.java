package com.example;

public class App {

    // Custom internal class to demonstrate object creation
    public static class Developer {
        private String name;
        private String language;

        public Developer(String name, String language) {
            this.name = name;
            this.language = language;
        }

        public void printDetails() {
            System.out.println("🚀 Hello from AWS EC2!");
            System.out.println("Developer: " + name);
            System.out.println("Language: " + language);
        }
    }

    // Main entry point of the application
    public static void main(String[] args) {
        Developer dev = new Developer("Cloud Engineer", "Java 17/21");
        dev.printDetails();
    }
}
