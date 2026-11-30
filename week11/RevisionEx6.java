package week11;
import java.util.Scanner;
public class RevisionEx6{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = 0;

        System.out.print("Enter number: ");
        number = input.nextInt();

        if(number > 7){
            System.out.println(number + " is greater than 7");
        }else{
            System.out.println(number + " is not greater than 7");
        }
        /* >, >=, <, <=, ==, != */
        if(number > 7){
            System.out.println(number + " is greater than 7");
        }else if(number < 7){
            System.out.println(number + " is not greater than 7");
        }else{
            System.out.println(number + " is equal to 7");
        }

        input.close();
    }
}