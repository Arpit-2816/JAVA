package Arey;

import java.util.Arrays;
import java.util.Scanner;

public class Minimun {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of an element: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter the elements of array: ");
        for (int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Elements of array are: "+ Arrays.toString(arr));

        int min = arr[0];
        for (int i=0; i<arr.length; i++)
        {
            if(arr[0]>arr[i])
            {
                min = arr[i];
            }
        }
        System.out.print("The minimum element of a array is: "+min);
    }
}
