package week11;

import java.util.Scanner;
public class Exercise14{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a number: ");
        number = input.nextInt();
        
        if(number == 6 || number == 7){
            System.out.println("Number entered is 6 or 7");
        }else{
           System.out.println("Number entered is not 6 or 7"); 
        }

        input.close();
    }
}