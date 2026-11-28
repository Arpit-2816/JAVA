package Shery;

import java.util.Scanner;

public class F60__22 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNum = sc.nextInt();

        System.out.print("Enter operator: ");
        String operator = sc.next();

        System.out.print("Enter Second number: ");
        int secondNum = sc.nextInt();

        int result = 0;

        if (operator.equals("+"))
        {
          result = firstNum + secondNum ;
          System.out.print("\nresult: " + firstNum + " " + operator + " " + secondNum + " = " + result);
        }
        else if (operator.equals("-"))
        {
            result = firstNum - secondNum;
            System.out.print("\nresult: " + firstNum + " " + operator + " " + secondNum + " = " + result);
        }
        else if (operator.equals("/"))
        {
            result = firstNum / secondNum;
            System.out.print("\nresult: " + firstNum + " " + operator + " " + secondNum + " = " + result);
        }
        else if (operator.equals("*"))
        {
            result = firstNum * secondNum;
            System.out.print("\nresult: " + firstNum + " " + operator + " " + secondNum + " = " + result);
        }
        else if (operator.equals("%"))
        {
            if(secondNum==0)
            {
                System.out.print("Error: Modulo by zero.");
            }
            else
            {
                result = firstNum % secondNum;
                System.out.println("\nresult: "+ firstNum + " " + operator + " " + secondNum + " = " + result );
            }
        }
        else
        {
            System.out.print("Error: Invalid operator.");
        }
        sc.close();
    }
}



                                  // SOUL STONE ACHIEVED