package week11;

import java.util.Scanner;
public class Exercise6{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float num1, num2;

        System.out.print("Enter first decimal number: ");
        num1 = input.nextFloat();
        System.out.print("Enter second decimal number: ");
        num2 = input.nextFloat();

        System.out.println(num1 + " * " + num2 + " = " + Math.round((num1 * num2) * 100) / 100.0);

        input.close();
    }
}