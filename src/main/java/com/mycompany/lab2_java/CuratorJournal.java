package com.mycompany.lab2_java;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.io.*;

public class CuratorJournal {
    private static final Scanner scanner = new Scanner(System.in);
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
    private static final List<StudentRecord> records = new ArrayList<>();

    public static void main(String[] args) {
        sdf.setLenient(false);

        // завантаження існуючих записів
        loadFromFile();

        boolean running = true;
        while (running) {
            System.out.println("\n=== Curator Journal ===");
            System.out.println("1. Add a record");
            System.out.println("2. Show all records");
            System.out.println("3. Exit");
            System.out.print("Choose the action: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> addRecord();
                case "2" -> showRecords();
                case "3" -> {
                    saveToFile();
                    running = false;
                }
                default -> System.out.println("Wrong choice. Try again.");
            }
        }
    }

    private static void addRecord() {
        String lastName = inputWithValidation("Enter a surname: ",
                "^[А-Яа-яІіЇїЄєҐґA-Za-z]+$", "Surname must contain only letters.");
        String firstName = inputWithValidation("Enter a name: ",
                "^[А-Яа-яІіЇїЄєҐґA-Za-z]+$", "Name must contain only letters.");
        Date birthDate = inputDate("Enter a date of birth (dd.MM.yyyy): ");
        String phone = inputWithValidation("Enter a phone number: ",
                "^[0-9]{7,15}$", "Phone number must contain only numbers (7-15 digits).");
        String address = inputWithValidation("Enter an address (str., house number, apartment): ",
                ".+", "Address cannot be empty.");

        StudentRecord record = new StudentRecord(lastName, firstName, birthDate, phone, address);
        records.add(record);
        System.out.println("Record added successfully!");
    }

    private static void showRecords() {
        if (records.isEmpty()) {
            System.out.println("There are no records.");
        } else {
            System.out.println("\n--- All records ---");
            for (StudentRecord r : records) {
                System.out.println(r);
            }
        }
    }

    private static String inputWithValidation(String prompt, String regex, String errorMsg) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.matches(regex)) {
                return input;
            } else {
                System.out.println("X " + errorMsg);
            }
        }
    }

    private static Date inputDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return sdf.parse(input);
            } catch (ParseException e) {
                System.out.println("Wrong date format! Use dd.MM.yyyy");
            }
        }
    }

    private static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("records.csv", false))) {
            for (StudentRecord r : records) {
                writer.println(r.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error while recording in a file: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        File file = new File("records.csv");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                StudentRecord r = StudentRecord.fromCSV(line);
                if (r != null) records.add(r);
            }
        } catch (IOException e) {
            System.out.println("Error while trying to read a file: " + e.getMessage());
        }
    }
}
