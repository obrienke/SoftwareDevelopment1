package week11;

import java.util.Scanner;
public class Exercise10{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a number: ");
        number = input.nextInt();
        
        if(number > 10){
            System.out.println(number + " is greater than 10 so it is updated to: " + (number + 2));
        }else{
            System.out.println(number + " is greater than 10 so it is updated to: " + (number - 2));
        }
        
        input.close();
    }
}