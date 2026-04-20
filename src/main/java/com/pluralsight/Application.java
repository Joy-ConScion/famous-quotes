package com.pluralsight;

import java.util.Scanner;

public class Application {
    static Scanner input = new Scanner(System.in);

    //    int input = input.nextInt();
    public static void main(String[] args) {
        String[] feQuotes = {
                "Raging Sword Hand!",
                "I hope this works...",
                "One miracle after another has made this possible. Now, it's time for one more!",
                "If your desire to win is stronger than your opponent's, you've already won. Your mind is your most important weapon.",
                "You're a stepping stone, and I'm moving up. Don't take it personally",
                "Pick a God and Pray",
                "You Can Still Change Your Fate. You Don't Lose By Retreating.",
                "I challenge my fate!",
                "This is the end!",
                "For those we must protect!",
        };
        System.out.println("Choose a quote (1-10): ");
        int quoteNumber = input.nextInt();
        int feQuoteIndex = quoteNumber - 1;
        try {
            System.out.println(feQuotes[feQuoteIndex]);
        } catch (Exception e) {
            e.printStackTrace();
        }
//      You can include the bottom code to print a line instead of error message catch
//            System.out.println("Invalid, try again.");
    }
}
