package week11;
import java.util.Scanner;
public class Exercise16{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // code goes here
        int x = 0;
        System.out.print("Enter a number: ");
        x  = input.nextInt();

        if(x >= 5 && x <= 12){
            x = x + 10;
        }else if(x >= 15 && x <= 22){
            x = x + 20;
        }else if(x >= 25 && x <= 32){
            x = x + 30; 
        }else if(x >= 35 && x <= 42){
            x = x + 40;
        }else{
            x = x + 50;
        }

        System.out.println("Number is updated to " + x);
        input.close();
    }
}