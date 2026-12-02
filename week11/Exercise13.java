package week11;

import java.util.Scanner;
public class Exercise13{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a number: ");
        number = input.nextInt();
        
        if(number > 200){
            System.out.println(number + " is not from 1 to 100 or 101 to 200");
        }else if(number > 100){
            System.out.println(number + " is from 101 to 200");
        }else if(number > 0){
            System.out.println(number + " is from 1 to 100");
        }else{
           System.out.println(number + " is not from 1 to 100 or 101 to 200"); 
        }

        input.close();
    }
}