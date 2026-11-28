package Shery;

import java.util.Scanner;

public class F60_7 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        int hrs = sc.nextInt();

        System.out.print("Enter minutes: ");
        int min = sc.nextInt();

        int total_min = (hrs*60)+min;
        System.out.println("Total number of minutes: "+ total_min);
    }
}
