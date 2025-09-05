/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guessthenumber;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */


public class GuessTheNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Fix a number
        int secretNumber = 7;

        // Step 2: Ask the user to guess
        System.out.print("Guess a number between 1 and 10: ");
        int guess = scanner.nextInt();

        // Step 3 & 4: Keep looping until the guess is correct
        while (guess != secretNumber) {
            System.out.println("Try again!");
            System.out.print("Guess a number between 1 and 10: ");
            guess = scanner.nextInt();
        }

        // Step 5: Correct guess
        System.out.println("Congratulations! You guessed it!");

        scanner.close();
    }
}

