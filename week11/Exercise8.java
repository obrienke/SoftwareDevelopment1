package week11;

import java.util.Scanner;
public class Exercise8{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text;

        System.out.print("Enter some text: ");
        text = input.nextLine();
        
        System.out.println("First character and last characters from \"" + text + "\" are: '" + 
                            text.charAt(0) + "' and '" + text.charAt(text.length() - 1) + "'");
        
        input.close();
    }
}