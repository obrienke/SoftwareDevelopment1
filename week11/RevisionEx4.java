package week11;
import java.util.Scanner;
public class RevisionEx4{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2, result;
        System.out.print("Enter number 1: ");
        num1 = input.nextInt();
        System.out.print("Enter number 2: ");
        num2 = input.nextInt();

        result = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + result);
        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        input.close();
    }
}