package week11;

import java.util.Scanner;
public class Exercise7{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text;

        System.out.print("Enter some text: ");
        text = input.nextLine();
        
        System.out.println("All characters from \"" + text + "\" converted to uppercase: " + text.toUpperCase());
        
        input.close();
    }
}