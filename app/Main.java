package app;

import java.util.Scanner;
import model.*;
import database.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ComplaintDAO dao = new ComplaintDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. User");
            System.out.println("2. Admin");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            String ch = sc.nextLine();

            try {
                if (ch.equals("1"))
                    userMenu();
                else if (ch.equals("2"))
                    login();
                else if (ch.equals("3"))
                    break;
                else
                    System.out.println("Invalid Choice");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // User Menu
    static void userMenu() throws Exception {

        while (true) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Register Complaint");
            System.out.println("2. Track Complaint");
            System.out.println("3. Back");

            System.out.print("Enter Choice: ");
            String ch = sc.nextLine();

            if (ch.equals("1"))
                register();

            else if (ch.equals("2")) {
                System.out.print("Enter ID: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                dao.track(id, email);
            }

            else if (ch.equals("3"))
                break;

            else
                System.out.println("Invalid Choice");
        }
    }

    // Register Complaint
    static void register() throws Exception {

        System.out.print("Enter Name: ");
        Customer c = new Customer(sc.nextLine());

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Mobile: ");
        String mobile = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Description: ");
        String desc = sc.nextLine();

        Complaint complaint = new Complaint(
            c.getName(), email, mobile, category, desc);

        int id = dao.add(complaint);

        System.out.println("Complaint Registered");
        System.out.println("Complaint ID: " + id);
    }

    // Admin Login
    static void login() throws Exception {

        System.out.print("Enter Username: ");
        String name = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (dao.login(name, password)) {
            Admin a = new Admin(name);
            System.out.println("Welcome " + a.getName());
            adminMenu();
        } else {
            System.out.println("Invalid Login");
        }
    }

    // Admin Menu
    static void adminMenu() throws Exception {

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View All Complaints");
            System.out.println("2. Search by ID");
            System.out.println("3. Search by Name");
            System.out.println("4. Update Status");
            System.out.println("5. Delete Complaint");
            System.out.println("6. Logout");

            System.out.print("Enter Choice: ");
            String ch = sc.nextLine();

            switch (ch) {

                case "1":
                    ComplaintThread t = new ComplaintThread();
                    t.start();
                    t.join();
                    break;

                case "2":
                    System.out.print("Enter ID: ");
                    dao.search(Integer.parseInt(sc.nextLine()));
                    break;

                case "3":
                    System.out.print("Enter Name: ");
                    dao.search(sc.nextLine());
                    break;

                case "4":
                    update();
                    break;

                case "5":
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    if (dao.delete(id))
                        System.out.println("Complaint Deleted");
                    else
                        System.out.println("Complaint Not Found");

                    break;

                case "6":
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // Update Status
    static void update() throws Exception {

        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.println("1. Pending");
        System.out.println("2. In Progress");
        System.out.println("3. Resolved");

        System.out.print("Select Status: ");
        String ch = sc.nextLine();

        String status;

        if (ch.equals("1"))
            status = "Pending";
        else if (ch.equals("2"))
            status = "In Progress";
        else if (ch.equals("3"))
            status = "Resolved";
        else {
            System.out.println("Invalid Status");
            return;
        }

        if (dao.update(id, status))
            System.out.println("Status Updated");
        else
            System.out.println("Complaint Not Found");
    }
}

// Multithreading
class ComplaintThread extends Thread {

    public void run() {
        try {
            Main.dao.all();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}