package Arey;

import java.util.Arrays;
import java.util.Scanner;

public class Maximum {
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

        int max = arr[0];
        for (int i=0; i<arr.length; i++)
        {
            if(arr[i]>arr[0])
            {
              max = arr[i];
            }
        }
        System.out.print("The maximum element of a array is: "+max);
    }
}
