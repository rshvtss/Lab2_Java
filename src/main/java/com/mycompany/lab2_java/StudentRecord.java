package com.mycompany.lab2_java;

import java.text.SimpleDateFormat;
import java.util.Date;

public class StudentRecord {
    private String lastName;
    private String firstName;
    private Date birthDate;
    private String phone;
    private String address;

    public StudentRecord(String lastName, String firstName, Date birthDate, String phone, String address) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = address;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        return "Surname: " + lastName +
                ", Name: " + firstName +
                ", Date of birth: " + sdf.format(birthDate) +
                ", Phone number: " + phone +
                ", Address: " + address;
    }

    public String toCSV() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        return lastName + ";" + firstName + ";" + sdf.format(birthDate) + ";" + phone + ";" + address;
    }

    public static StudentRecord fromCSV(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 5) return null;
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
            return new StudentRecord(parts[0], parts[1], sdf.parse(parts[2]), parts[3], parts[4]);
        } catch (Exception e) {
            return null;
        }
    }
}
