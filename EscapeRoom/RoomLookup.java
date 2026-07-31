/*
 * Class Name: RoomLookup
 * Student Number: 23369050
 * Class Description: Reads escape room data from a file and allows the user to search for rooms by name
 */

import java.io.*;
import java.util.Scanner;

public class RoomLookup {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in); // for user input

        // ask user for file name
        System.out.print("Enter file name >> ");
        String fileName = keyboard.nextLine();

        // open the file
        try {
            Scanner fileScanner = new Scanner(new File(fileName));

            // check if file is empty
            if (!fileScanner.hasNextLine()) {
                System.out.println("\"" + fileName + "\" is an empty file, program closing");
                fileScanner.close();
                keyboard.close();
                return; // stops program without using System.exit()
            }

            // ask user for room name to search
            System.out.print("Enter room name >> ");
            String search = keyboard.nextLine().toLowerCase(); // lowercase for case insensitive search

            // Task 1 - Room Lookup - record in the following format: RoomName~Difficulty~MaxPlayers~TimeLimit~Theme
            // x ----> parts[0] = "The Huanted Lab"
            String[] roomNames = new String[100]; // name of room ( text, speaces, ~)
            String[] difficulty = new String[100]; //integer from 1-5 ( 1 easiest 5 hardest) ~ 
            String[] maxPlayers = new String[100]; // max no. of players allowed(integer)
            String[] timeLimit = new String[100]; // the tie allowed in mins = (integer)
            String[] theme = new String[100]; // text more than one word (usually) 
            int count = 0; // tells us how many rooms we found 

            while (fileScanner.hasNextLine()) { // read line too see if another file here = 4 
            String line = fileScanner.nextLine(); // to split it by ~ 5
            String[] parts = line.split("~"); 
            roomNames[count] = parts[0];
            difficulty[count] = parts[1];
            maxPlayers[count] = parts[2];
            timeLimit[count] = parts[3];
            theme[count] = parts[4];
            count++; // move to next block 
            }
          // Tasl 2 - show exact match 
          boolean exactFound = false; // true or false 
          for (int i = 0; i < count; i++ ) {
            if (roomNames[i].toLowerCase().equals(search)) { // should give exact match
             System.out.println("Room: " + roomNames[i] );  
             System.out.println("Difficulty: " + difficulty[i] + "/5");
             System.out.println("Max Players: " + maxPlayers[i]);
             System.out.println("Time Limit: " + timeLimit[i] + " minutes");
             System.out.println("Theme: " + theme[i]); // "Sci-Fi"
             exactFound = true; 
          }
          }
          // if no exact match = look for partial matches
          if (!exactFound) {
            System.out.println("No matches for \"" + search + "\"");
            boolean partialFound = false; // to see if it found any parical matchs
            for (int i = 0; i < count; i++) {
                if (roomNames[i].toLowerCase().contains(search)) {
                    if (!partialFound) {
                        System.out.println("partial matches found: ");
                        partialFound = true; 
                    }
                    System.out.println("-" + roomNames[i]);
                }
            }
                // if no partial match is found
                if (!partialFound) {
                    System.out.println("No rooms found matching \"" + search + "\"");
                }
            } 
          fileScanner.close();
          keyboard.close();


        } catch (IOException e) { // ino yad begir 
            // so that if file wasnt found it woudlnt crash 
            System.out.println("File not found");
        }
    }
}