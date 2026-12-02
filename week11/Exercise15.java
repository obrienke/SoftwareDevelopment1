package week11;

import java.util.Scanner;
public class Exercise15{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1, number2;

        System.out.print("Enter first number: ");
        number1 = input.nextInt();
        System.out.print("Enter second number: ");
        number2 = input.nextInt();
        
        if((number1 == 6 && number2 == 7) || (number1 == 7 && number2 == 6)){
            System.out.println("Numbers entered are 6 7");
        }else if(number1 == 6 || number1 == 7 || number2 == 6 || number2 == 7){
            System.out.println("One of the numbers entered is 6 or 7");
        }else{
            System.out.println("None of the numbers entered is 6 or 7");
        }
        input.close();
    }
}