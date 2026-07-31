
/*
 * Class Name: SessionManager
 * Student Number: 23369050
 * Class Description: Driver class that manages escape rooms and teams through a menu system
 */

import java.util.Scanner;

public class SessionManager {

    private Room room1;
    private Room room2;
    private Scanner kb;

    public static void main(String[] args) {
        SessionManager manager = new SessionManager(); // create manager object
        manager.run(); // start the program
    }

    public SessionManager() {
        room1 = null; // no room yet
        room2 = null; // no room yet
        kb = new Scanner(System.in);
    }

    public void run() {
        int choice = 0;
        // while (choice != 6 || choice != 0) { // was looping forever bc both cant be true at same time
        while (choice != 6) {
            displayMenu();
            choice = kb.nextInt();
            kb.nextLine(); // clears leftover line after reading number
            process(choice);
        }
    }

    public void displayMenu() {
        System.out.println();
        System.out.println("Escape Room Manager - Main Menu");
        System.out.println("  1. Add Room");
        System.out.println("  2. Assign Team");
        System.out.println("  3. Start Session");
        System.out.println("  4. End Session");
        System.out.println("  5. Display");
        System.out.println("  6. Exit");
        System.out.print("Enter choice >> ");
    }

    public void process(int choice) {
        switch (choice) {
            case 1: addRoom();      break;
            case 2: addTeam();      break;
            case 3: startSession(); break;
            case 4: endSession();   break;
            case 5: display();      break;
            case 6: System.out.println("Goodbye!"); break;
            default: System.out.println("Invalid choice, please try again.");
        }
    }

    public void addRoom() {
        // if (room1 == null && room2 == null) { // wasnt checking room2 properly
        if (room1 != null && room2 != null) {
            System.out.println("Both Room slots are taken, cannot add more Rooms");
            return;
        }

        System.out.print("Enter Room id >> ");
        String roomId = kb.nextLine();

        // check if room id already exists
        if (room1 != null && room1.getRoomId().equalsIgnoreCase(roomId)) {
            System.out.println("Room id already in use");
            return;
        }
        if (room2 != null && room2.getRoomId().equalsIgnoreCase(roomId)) {
            System.out.println("Room id already in use");
            return;
        }

        System.out.print("Enter difficulty (1-5) >> ");
        int difficulty = kb.nextInt();
        kb.nextLine(); // clears leftover line after reading number

        // use room1 first if available
        if (room1 == null) {
            room1 = new Room(roomId, difficulty);
        } else {
            room2 = new Room(roomId, difficulty);
        }
    }

    public void addTeam() {
        // check at least one room exists
        if (room1 == null && room2 == null) {
            System.out.println("Cannot assign Teams, no Rooms. Add at least one Room first.");
            return;
        }

        System.out.print("Enter Room id >> ");
        String roomId = kb.nextLine();

        // find the room that matches
        // if (room1.getRoomId().equalsIgnoreCase(roomId)) { // crashed when room1 was null
        Room selectedRoom = null;
        if (room1 != null && room1.getRoomId().equalsIgnoreCase(roomId)) {
            selectedRoom = room1;
        } else if (room2 != null && room2.getRoomId().equalsIgnoreCase(roomId)) {
            selectedRoom = room2;
        }

        if (selectedRoom == null) {
            System.out.println("Room not found");
            return;
        }

        if (selectedRoom.hasTeam()) {
            System.out.println("This Room already has a Team assigned");
            return;
        }

        System.out.print("Enter Team id >> ");
        String teamId = kb.nextLine();

        // check team id is unique across both rooms
        if (room1 != null && room1.hasTeam() && room1.getTeamId().equals(teamId)) {
            System.out.println("Team id's must be unique, this Team id is already in use");
            return;
        }
        if (room2 != null && room2.hasTeam() && room2.getTeamId().equals(teamId)) {
            System.out.println("Team id's must be unique, this Team id is already in use");
            return;
        }

        System.out.print("Enter Team name >> ");
        String teamName = kb.nextLine();

        selectedRoom.addTeam(teamName, teamId); // add team to the room
    }

    public void startSession() {
        if (room1 == null && room2 == null) {
            System.out.println("No Rooms exist, add a Room first");
            return;
        }

        System.out.print("Enter Room id >> ");
        String roomId = kb.nextLine();

        // find the room that matches
        Room selectedRoom = null;
        if (room1 != null && room1.getRoomId().equalsIgnoreCase(roomId)) {
            selectedRoom = room1;
        } else if (room2 != null && room2.getRoomId().equalsIgnoreCase(roomId)) {
            selectedRoom = room2;
        }

        if (selectedRoom == null) {
            System.out.println("Room not found");
            return;
        }

        // if (selectedRoom.hasTeam() == false) { // works but ! is cleaner
        if (!selectedRoom.hasTeam()) {
            System.out.println("No Team assigned to this Room");
            return;
        }

        if (selectedRoom.inSession()) {
            System.out.println("This Room is already in session");
            return;
        }

        if (!selectedRoom.canAttempt()) {
            System.out.println("The Team in this Room does not meet the difficulty requirement");
            return;
        }

        selectedRoom.startSession(); // start the session
        System.out.println("Session started!");
    }

    public void endSession() {
        if (room1 == null && room2 == null) {
            System.out.println("No Rooms exist, add a Room first");
            return;
        }

        System.out.print("Enter Room id >> ");
        String roomId = kb.nextLine();

        // find the room that matches
        Room selectedRoom = null;
        if (room1 != null && room1.getRoomId().equalsIgnoreCase(roomId)) {
            selectedRoom = room1;
        } else if (room2 != null && room2.getRoomId().equalsIgnoreCase(roomId)) {
            selectedRoom = room2;
        }

        if (selectedRoom == null) {
            System.out.println("Room not found");
            return;
        }

        // if (selectedRoom.inSession() == false) { // works but ! is cleaner
        if (!selectedRoom.inSession()) {
            System.out.println("This Room is not in session");
            return;
        }

        selectedRoom.endSession(); // end the session
        System.out.println("Session ended");
    }

    public void display() {
        if (room1 == null && room2 == null) {
            System.out.println("Session Manager Information");
            System.out.println("There are no Rooms in the Session Manager");
            return;
        }

        System.out.println("Session Manager Information");
        // System.out.println(room1.toString()); // crashed when room1 was null
        if (room1 != null) {
            System.out.println(room1.toString());
        }
        if (room2 != null) {
            System.out.println(room2.toString());
        }
    }
}