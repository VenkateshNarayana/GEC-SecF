
/*
Author : 
Date   : 21-01-26
This is to demonstrate the usage of SWITCH case 
and print the day of the week
*/
import java.util.Scanner;

public class DayOfWeek {
    public static void main(String[] args) {
        int day;
        Scanner scObject = new Scanner(System.in);
        System.out.print("Enter the day of the week(1-7):");
        day = scObject.nextInt();
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day..please enter between (1-7)");
        }
    }

}
