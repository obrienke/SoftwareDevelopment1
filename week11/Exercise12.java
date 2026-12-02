package week11;

import java.util.Scanner;
public class Exercise12{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a number: ");
        number = input.nextInt();
        
        if(number > 0 && number <= 100){
            System.out.println(number + " is from 1 to 100");
        }else{
           System.out.println(number + " is not from 1 to 100"); 
        }

        input.close();
    }
}