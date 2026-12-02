package week11;

import java.util.Scanner;
public class Exercise4{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String model = "Kevin";
        int year = 84;
        float engine = 1.867f;

        System.out.print("Enter car model: ");
        model = input.next();
        System.out.print("Enter year: ");
        year = input.nextInt();
        System.out.print("Enter engine size: ");
        engine = input.nextFloat();

        System.out.println("******************");
        System.out.println("* Model: " + model + "\t *");
        System.out.println("* Year: " + year + "\t *");
        System.out.println("* Engine: " + engine + "\t *");
        System.out.println("******************");

        input.close();
    }
}