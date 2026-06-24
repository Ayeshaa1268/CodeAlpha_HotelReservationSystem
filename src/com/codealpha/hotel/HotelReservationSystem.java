package com.codealpha.hotel;

import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard", 5000));
        rooms.add(new Room(102, "Deluxe", 8000));
        rooms.add(new Room(103, "Suite", 12000));

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Search Booking");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                for (Room room : rooms) {

                    System.out.println(
                            room.getRoomNumber() + " | "
                                    + room.getCategory() + " | Rs."
                                    + room.getPrice() + " | "
                                    + (room.isBooked() ? "Booked" : "Available"));
                }
                break;

            case 2:

                System.out.print("Customer Name: ");
                String customer = sc.nextLine();

                System.out.print("Room Number: ");
                int roomNo = sc.nextInt();

                for (Room room : rooms) {

                    if (room.getRoomNumber() == roomNo) {

                        if (!room.isBooked()) {

                            room.bookRoom(customer);

                            System.out.println("Booking Successful");
                            System.out.println("Customer: " + customer);
                            System.out.println("Category: " + room.getCategory());
                            System.out.println("Bill: Rs." + room.getPrice());

                        } else {
                            System.out.println("Already Booked");
                        }
                    }
                }
                break;

            case 3:

                System.out.print("Room Number: ");
                int cancel = sc.nextInt();

                for (Room room : rooms) {

                    if (room.getRoomNumber() == cancel) {

                        room.cancelBooking();
                        System.out.println("Booking Cancelled");
                    }
                }
                break;

            case 4:

                System.out.print("Customer Name: ");
                String search = sc.nextLine();

                boolean found = false;

                for (Room room : rooms) {

                    if (room.getCustomerName().equalsIgnoreCase(search)) {

                        System.out.println("Room Found");
                        System.out.println("Room Number: "
                                + room.getRoomNumber());

                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No Booking Found");
                }

                break;

            case 5:

                System.out.println("Program Closed");
                sc.close();
                System.exit(0);
            }
        }
    }
}
