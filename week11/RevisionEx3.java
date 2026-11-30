package week11;
import java.util.Scanner;
public class RevisionEx3{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String drink;
        int qty;
        float volume = 0.0f;

        System.out.print("Enter drink: ");
        drink = input.next();
        System.out.print("Enter quantity: "); 
        qty = input.nextInt();   
        System.out.print("Enter volume: ");
        volume = input.nextFloat();  
        
        System.out.println("Drink: " + drink);
        System.out.println("Quantity: " + qty);
        System.out.println("Volume: " + volume);
        input.close();
    }
}