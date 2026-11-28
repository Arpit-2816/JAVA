package Arey;

import java.util.Scanner;
import java.util.Arrays;

public class Present_Or_Not {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the integer: ");
        int n = sc.nextInt();

        System.out.print("Enter the elements of array: ");
        int[] pre = new int[8];

        for (int i=0; i<pre.length; i++)
        {
            pre[i] = sc.nextInt();
        }

        System.out.println("Your array: "+Arrays.toString(pre));

        boolean isPresent = false;
        for(int i=0; i<pre.length; i++)
        {
            if(pre[i]==n)
            {
                isPresent = true;
                break;
            }

        }
        System.out.println();

        if (isPresent)
        {
            System.out.print("Given integer is Present");
        }
        else
        {
            System.out.print("Given integer is Not Present");
        }
    }
}
