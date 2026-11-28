package Shery;                            // CONDITIONAL

import java.util.Scanner;

public class F60__11 {
   public static void main(String[] args)
   {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter the first integer: ");
       int a = sc.nextInt();

       System.out.print("Enter the second integer: ");
       int b = sc.nextInt();

       if (a==b)
       {
           System.out.print("The two integers are equal");
       }
       else{
           System.out.print("The two integres are not equal");
       }
   }
}
