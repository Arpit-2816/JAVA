package Methods;

import java.util.Scanner;

public class Average {
   static int sum(int...arr)
   {
       int result = 0;

       for(int a:arr)
       {
           result = result + a;
       }
       return result / arr.length;
   }

   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter the value of n: ");
       int n = sc.nextInt();

       System.out.print("Enter " + n + " elements of array: ");
       int[] arr = new int[n];

       for(int i=0; i< arr.length; i++)
       {
           arr[i] = sc.nextInt();
       }

       System.out.print("The sum of average of array is: "+sum(arr));

       sc.close();
    }

}
