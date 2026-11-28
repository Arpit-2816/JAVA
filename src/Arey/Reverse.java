package Arey;

import java.util.Arrays;
import java.util.Scanner;

public class Reverse {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        System.out.print("Enter the elements of array: ");
        int[] rev = new int[n];
        for (int i=0; i<rev.length; i++)
        {
            rev[i] = sc.nextInt();
        }
        System.out.println("Elements of array: "+ Arrays.toString(rev));

        System.out.print("After reversing a array: ");
        for(int i=rev.length-1; i>=0; i--)
        {
            System.out.print(rev[i]+" ");
        }

    }
}
