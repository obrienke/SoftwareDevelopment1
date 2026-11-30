package week11;
import java.util.Scanner;
public class Revision{
    public static void main(String[] args) {
        System.out.println("+++++++++++++");
        System.out.println("+++++++++++++");
        int number = 5;
        float dec = 1.54f;
        String name = "Tom";
        System.out.println(name + " is a boring name. " + number + " and " + dec + " are exciting numbers.");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a whole number: ");
        number = input.nextInt();
        System.out.print("Enter a decimal number: ");
        dec = input.nextFloat();
        System.out.print("Enter a name: ");
        name = input.next();
        System.out.println(name + " is a good name. " + number + " and " + dec + " are exciting numbers.");
        int total = 5 - 4 + (3 * 2) - (3 / 3) + (10 - 3) * 2;
        System.out.println("Total: " + total);
        System.out.println(name.length());
        float dec1 = 23.2352435f;
        System.out.println(dec1 + " rounded to 2 decimal places: " + Math.round(dec1 * 100.0)/100.0);
        input.close();
    }
}
