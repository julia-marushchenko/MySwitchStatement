/**
 *  Java program to demonstrate switch statement.
 */

package com.myswitchcase;

/**
 *  Main class.
 */
public class Main {

    // Main method to drive java program.
    public static void main(String[] args) {

        // Creating string variable.
        String weather = "rainy";

        // Switch case.
        switch (weather) {
            case "rainy" :
                System.out.println("Take an umbrella.");
                break;
            case "sunny" :
                System.out.println("Wear sunglasses.");
                break;
            default:
                System.out.println("Check weather forecast.");

        }
    }
}