package week11;
import java.util.Scanner;
public class RevisionEx5{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text;

        System.out.print("Enter some text: ");
        text = input.next();

        System.out.println(text.toUpperCase());
        System.out.println(text.charAt(0));
        System.out.println(text.equals("kevin"));
        input.close();
    }
}