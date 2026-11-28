package Shery;

import java.util.Scanner;

public class F60___28 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int sumEven = 0;
        int sumOdd = 0;

        for (int i=1; i<=n; i++)
        {
            if(i%2==0)
            {
              sumEven = sumEven + i;
            }
            else if (i%2!=0)
            {
                sumOdd = sumOdd + i;
            }
        }
        System.out.println("Sum of even numbers upto "+ n + " : " + sumEven);
        System.out.print("Sum of odd numbers upto "+ n + " : " + sumOdd);
    }
}
