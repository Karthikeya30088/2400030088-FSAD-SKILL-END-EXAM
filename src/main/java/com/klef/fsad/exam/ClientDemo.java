package com.klef.fsad.exam;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Hospital Management Menu =====");
            System.out.println("1. Insert Hospital Record");
            System.out.println("2. View Hospital Record By ID");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                insertHospital(sessionFactory, sc);
            } else if (choice == 2) {
                viewHospitalById(sessionFactory, sc);
            } else if (choice == 3) {
                sessionFactory.close();
                sc.close();
                System.out.println("Application closed successfully.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void insertHospital(SessionFactory sessionFactory, Scanner sc) {

        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Hospital Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contactNumber = sc.nextLine();

        System.out.print("Enter Number of Beds: ");
        int numberOfBeds = sc.nextInt();
        sc.nextLine();

        Hospital hospital = new Hospital();
        hospital.setName(name);
        hospital.setDescription(description);
        hospital.setDate(new Date());
        hospital.setStatus(status);
        hospital.setLocation(location);
        hospital.setContactNumber(contactNumber);
        hospital.setNumberOfBeds(numberOfBeds);

        session.save(hospital);

        tx.commit();
        session.close();

        System.out.println("Hospital record inserted successfully.");
        System.out.println("Generated Hospital ID: " + hospital.getId());
    }

    public static void viewHospitalById(SessionFactory sessionFactory, Scanner sc) {

        Session session = sessionFactory.openSession();

        System.out.print("Enter Hospital ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Hospital hospital = session.get(Hospital.class, id);

        if (hospital != null) {
            System.out.println("\n===== Hospital Details =====");
            System.out.println("ID: " + hospital.getId());
            System.out.println("Name: " + hospital.getName());
            System.out.println("Description: " + hospital.getDescription());
            System.out.println("Date: " + hospital.getDate());
            System.out.println("Status: " + hospital.getStatus());
            System.out.println("Location: " + hospital.getLocation());
            System.out.println("Contact Number: " + hospital.getContactNumber());
            System.out.println("Number of Beds: " + hospital.getNumberOfBeds());
        } else {
            System.out.println("No hospital found with ID: " + id);
        }

        session.close();
    }
}