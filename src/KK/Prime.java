package KK;

import java.util.Scanner;

public class Prime {
    public static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        if(num<=1)
        {
            System.out.print("Not Prime");
            return;
        }

        int n = 2;
        while(n < num)
        {
            if (num%n==0)
            {
                System.out.print("Not Prime");
                return;
            }
            else
            {
                n = n+1;
            }
        }
            System.out.print("Prime");

    }
}
