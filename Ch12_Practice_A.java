/*
 * Name: Numbers in array
 * Purpose: To return a random number from an array of random numbers based on user input
 * Programmer: Biruk Yidnekachew
 * Date: 05 November 2025
 */

// Imports Scanner
import java.util.Scanner;

public class Ch12_Practice_A{
    public static void main(String[] args){
        // Creates scanner object
        Scanner keyboard = new Scanner(System.in);

        // Declares random nums array and populates with numbers
        int[] nums = new int[100];
        for (int i=0; i<nums.length; i++){
            nums[i] = (int)(Math.random() * ((1000) + 1));
        }

        // Declares  and accepts user input
        int userInput;
        System.out.print("Enter index to find number: ");

        // Try-Catch to ensure user input is within bounds
        try{
            // Returns number if proper input
            userInput = keyboard.nextInt();
            System.out.println("Number at " + userInput + " is " + nums[userInput]);
        }
        catch(Exception e){
            // Exception message
            System.out.println("Out of Bounds");
        }
    }
}