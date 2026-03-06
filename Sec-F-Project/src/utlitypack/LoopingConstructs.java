
/*
Author :
Date   : 28-01-26

Looping/Iteration constructs
1. for loop
2. while loop
3. do while loop
*/
import java.util.Scanner;

public class LoopingConstructs {
    public static void main(String[] args) {
        byte option;
        Scanner scObj = new Scanner(System.in);
        do {
            System.out.println("PROGRAM MENU");
            System.out.println("Option 1: Finding even numbers");
            System.out.println("Option 2: Printing the digits of a number");
            System.out.println("Option 3: Exit");

            System.out.print("Enter the option[1-3]:");
            option = scObj.nextByte();
            switch (option) {
                case 1: {
                    // print the even numbers between 1 and 10
                    // using for loop
                    System.out.print("Enter end number:");
                    byte num = scObj.nextByte();
                    for (byte i = 0; i <= num; i += 2) {
                        System.out.println(i);
                    }
                    break;
                }
                case 2: {
                    // extracting the digits from number
                    // using while
                    int number = 4567;
                    System.out.println("Enter a number :");
                    number = scObj.nextInt();
                    while (number != 0) {
                        int digit = number % 10;
                        System.out.println("Digit=" + digit);
                        number /= 10;
                    }
                    System.out.println("Value of number outside While:" + number);
                    break;
                }
                case 3: {
                    System.out.println("Thanks for using program");
                    break;
                }
                default:
                    System.out.println("Please enter a valid option between 1 and 3");
                    break;
            }
        } while (option != 3);

    }
}
