package com.practiceproblems;

import java.util.Random;
import java.util.Scanner;

/*1.Guess the Random Number Game

Write a Java program to develop a random number guessing game with the following requirements:

1.Generate a random number between 1 and 100.
2.Allow the user a maximum of 3 chances to guess the correct number.
3.If the guessed number is less than the random number, display "Too Low! Try Again."
4.If the guessed number is greater than the random number, display "Too High! Try Again."
5.If the user guesses correctly, display "Congratulations! You guessed the correct number." and stop the game.
6.If the user fails to guess the number within 3 chances, display "Game Over!" and reveal the correct number.*/

import java.util.Scanner;
import java.util.Random;

public class RandomGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int num = r.nextInt(100) + 1;  // max=100 && min=1
        int guess_number;
        int attempts = 3;
        //System.out.println("Random Number: " + num);

        while (attempts > 0) {

            System.out.println("This is your " + (4 - attempts) + " attempt");
            System.out.println("Enter your guess:");

            guess_number = sc.nextInt();

            if (num == guess_number) {
                System.out.println("Congratulations! You guessed the correct number.");
                return;
            }

            else if (num > guess_number) {
                System.out.println("Too Low! Try Again.");
            } else {
                System.out.println("Too High! Try Again.");
            }

            attempts--;
        }

        System.out.println("Game Over!");
        System.out.println("Correct number is: " + num);

    }
}
