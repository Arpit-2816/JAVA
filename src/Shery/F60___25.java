package Shery;

import java.util.Scanner;

public class F60___25 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int sum = 0;
        double avg = 0;

        for (int i=1; i<= n; i++)
        {
            sum = sum+i;
            avg = (double) sum/n;
        }
        System.out.println("The sum and average of a number " + n + " is : " + sum + " and " + avg);
    }
}
