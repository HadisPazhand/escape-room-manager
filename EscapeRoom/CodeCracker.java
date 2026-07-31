/*
 * Class Name: CodeCracker
 * Student Number: 23369050
 * Class Description: Simulates a door lock puzzle where the player guesses a randomly generated secret code
 */
import java.util.Random;
import java.util.Scanner;

public class CodeCracker {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in); 
        Random rand = new Random();

        // step 1 ask for no. digist must be 3-6
        int numDigits = 0;
        while (numDigits < 3 || numDigits > 6) {
            System.out.println("Enter number of digits (3-6)");
            numDigits = keyboard.nextInt(); 
        } 
/*} if (numDigits < 2 || numDigits > 7) {
            System.out.println("Invalid. Enter a number between 3 and 6 >>");
        }
        // then keep asking until vlaid 
*/ 

        // step 2 number of attempts ( 1 -10) 
        int numAttempts = 0;
        System.out.println("Enter number of attempts (1-10) >>");
        numAttempts = keyboard.nextInt();
        while (numAttempts < 1 || numAttempts > 10) {
            System.out.println("Invalid attemps must be (1-10)");
            numAttempts = keyboard.nextInt(); // to keep asking til valid 
        } 
       
        


        // step 3 secret code genrate using first varible 
        String secretCode = ""; // fill
        for (int i=0; i < numDigits; i++) {
        secretCode = secretCode + rand.nextInt(10); 
        }
        //  System.out.println("Secret code generated! You have 5 attempts to crack it.");
        System.out.println("Secret code generated! You have" + numAttempts + " attempts to crack it.");

        // step 4 let player guest - loop attmeots , check coreect postion 
int attemptCount = 0; // tracks how many attempts used
        boolean cracked = false;
while (attemptCount < numAttempts) {
    System.out.print("Attempt " + (attemptCount + 1) + " >> ");
    String guess = keyboard.next(); // read guess

if (guess.length() != numDigits) {
    System.out.println("Your guess must be exactly " + numDigits + " digits");
    continue;
}
    // to check correct postion
    int correctPosition = 0; // tracks how many digits are correct
for (int i = 0; i < numDigits; i++) {
    if (guess.charAt(i) == secretCode.charAt(i)) { // compare each digit
        correctPosition++; // add 1 if digit is in correct position
    }
}
    // chec if its fully correct 
          if (correctPosition == numDigits) {
                attemptCount++; // count this attempt
                cracked = true; 
                System.out.println("You cracked the code in " + attemptCount + " attempt(s)! The code was: " + secretCode);
                break; // stop the loop
            } else {
                // not fully correct, show how many were right
                System.out.println("Correct position: " + correctPosition);
                attemptCount++; // count this attempt
            }
        }

        // if all attempts used without cracking
        if (!cracked) {
            System.out.println("You failed to crack the code! The code was: " + secretCode);
        }
    
    // attemptCount++; // move to next attempt


keyboard.close();
}
}




