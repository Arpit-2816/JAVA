package Methods;

import java.util.Scanner;

public class Fabonaci {
    static int fab(int n)
    {
        if(n==1)
        {
            return 0;
        }
        else if(n==2)
        {
            return 1;
        }
        else
        {
           return fab(n-1)+fab(n-2);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int sum = 0;
        for(int i=0; i<n;i++)
        {
            System.out.print(fab(i)+" ");
            sum = sum + fab(i);
        }
        System.out.println();
        System.out.println("Sum = "+sum);
    }
}
