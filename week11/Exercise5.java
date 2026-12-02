package week11;

import java.util.Scanner;
public class Exercise5{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1, num2;

        System.out.print("Enter first number: ");
        num1 = input.nextInt();
        System.out.print("Enter second number: ");
        num2 = input.nextInt();

        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));

        input.close();
    }
}