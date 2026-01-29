import java.util.Scanner;
import java.util.Random;

/**
 * Project: Secure Password Generator
 * ---------------------------------------
 * Author/Credit: Group 16
 * 323592374	K.N.P Chandrasekara
 * 323587542	P.R.N.D Polgampola
 * 323588069	D.M.I.S Gunasingha
 * 323589842	R.F Fazna
 * 323591714	A.D.H Chamod Lakshitha
 * 323588923	R.D.P Rajapaksha
 * 323588265	I.D.D.P Iddamalgoda
 * 323590382	K.M.C.M Kumarasinghe
 * 323591917	M.U.F Asma
 * ---------------------------------------
 * (c) Copyright by Group 16.
 **/

public class Main {
    public static void main(String[] args) {

        // creating object from imported Scanner class to take inputs
        Scanner inputScanner = new Scanner(System.in);
        // creating an object from imported Random class to generating random numbers
        Random randomGenerator = new Random();

        /* here we have used data types
            -> Strings
            -> integer
            -> arrays
            -> boolean
        */

        String[] passwordSymbols = {"!", "@", "#", "$", "%", "^", "&", "*"};
        int[] passwordNumbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        String[] passwordCharacters = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
        String[] passwordUpperCases = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
        String symbolTest, passwordSymbol = "", passwordNumber = "", passwordChar = "", passwordUpperCase = "", finalPassword = "";
        int randomSymbol, randomNum, randomChar, randomUpper;
        boolean isInputValid = false; // to be ture use have to enter a valid input

        // giving an output from the system using System.out.print method
        System.out.println("<!-----------------------------------------!>");
        System.out.println("\tWELCOME TO SECURE PASSWORD GENERATOR");
        System.out.println("<!-----------------------------------------!>");

        // do while loop ensures that if the user input is invalid user directed again to the start.
        do {
            //taking an input into the system using the inputScanner class created above.
            System.out.print("\nDo you want to generate a password (Y/N) : ");
            symbolTest = inputScanner.nextLine(); // we use the nextLine because we are taking a String value into the system.

        /* using an if control statement to verify that weather user have inserted a valid input
           also uses the equalsIgnoreCase method to tell system to ignore the case of user input */
            if (symbolTest.equalsIgnoreCase("y") || symbolTest.equalsIgnoreCase("n")) {
                isInputValid = true; // since the user input is valid boolean value becomes ture.
                if (symbolTest.equalsIgnoreCase("y")) {

                    // uses for loop to iterate the inner for loop 2 times
                    for (int x = 1; x <= 2; x++) {
                        // this for loop iterate the code block inside 2 times
                        for (int i = 1; i <= 2; i++) {
                            randomSymbol = randomGenerator.nextInt(passwordSymbols.length);
                            passwordSymbol += passwordSymbols[randomSymbol];
                            randomNum = randomGenerator.nextInt(passwordNumbers.length);
                            passwordNumber += passwordNumbers[randomNum];
                            randomChar = randomGenerator.nextInt(passwordCharacters.length);
                            passwordChar += passwordCharacters[randomChar];
                            randomUpper = randomGenerator.nextInt(passwordUpperCases.length);
                            passwordUpperCase += passwordUpperCases[randomUpper];
                        }
                    }

                    finalPassword = passwordUpperCase + passwordSymbol + passwordNumber + passwordChar;
                    String shuffledPassword = shuffledPasswordCreator(finalPassword);
                    System.out.println("Non shuffled password : " + finalPassword);
                    System.out.println("Shuffled password : " + shuffledPassword);
                } else if (symbolTest.equalsIgnoreCase("n")) {
                    System.out.print("Good bye!");
                }
            }
            if (!isInputValid) {
                // if boolean value is still false this massage get displayed
                System.out.println("Invalid input! Try again with Y or N");
            }
        } while (!isInputValid);
    }

    // method to shuffle the characters of a given string
    public static String shuffledPasswordCreator(String str) {
        char[] chars = str.toCharArray();
        Random randomGenerator = new Random();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = randomGenerator.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }
}

