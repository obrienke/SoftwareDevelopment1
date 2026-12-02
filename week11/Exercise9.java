package week11;

import java.util.Scanner;
public class Exercise9{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a number: ");
        number = input.nextInt();
        
        System.out.println(number + " greater than 10: " + (number > 10));
        
        input.close();
    }
}