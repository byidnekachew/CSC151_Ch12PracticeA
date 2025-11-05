/*
 * Name: 
 * Purpose: 
 * Programmer: Biruk Yidnekachew
 * Date: 05 November 2025
 */

import java.util.Scanner;

public class Ch12_Practice_A{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);

        int[] nums = new int[100];
        for (int i=0; i<nums.length; i++){
            nums[i] = (int)(Math.random() * ((1000) + 1));
        }
        int userInput;

        System.out.print("Enter index to find number: ");
        try{
            userInput = keyboard.nextInt();
            System.out.println("Number at " + userInput + " is " + nums[userInput]);
        }
        catch(Exception e){
            System.out.println("Out of Bounds");
        }
    }
}