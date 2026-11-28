package Shery;

import java.util.Scanner;

public class F60___27 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the base(a) : ");
        int base = sc.nextInt();

        System.out.print("Enter the exponent(b): ");
        int exponent = sc.nextInt();

        double result = 1;
        for (int i=1; i<=exponent; i++)
        {
             result = Math.pow(base,exponent);

        }
        System.out.print(result);
    }
}
