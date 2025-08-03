
package act1prelim;

import java.util.Scanner;

public class Act1prelim {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Scenario 1: Positive, Negative, or Zero
        System.out.println("//instance 1");
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            System.out.println(number + " is a positive number");
        } else if (number < 0) {
            System.out.println(number + " is a negative number");
        } else {
            System.out.println("Inputted number Zero");
        }

    }
    
}
