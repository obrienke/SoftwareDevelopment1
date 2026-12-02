package week11;

import java.util.Scanner;
public class Exercise11{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name;

        System.out.print("Enter a name: ");
        name = input.next();
        
        System.out.println("Q. Is the name entered Kevin?");
        System.out.println("A. " + (name.toLowerCase().equals("kevin")));
        
        
        input.close();
    }
}