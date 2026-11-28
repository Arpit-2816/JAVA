package Shery;

import java.util.Scanner;

public class F60_7B {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of minutes: ");
        int min = sc.nextInt();

        int hrs = min/60 ;
        int minutes = min % 60;

        System.out.println(hrs+" hours and " + minutes + " minutes ");
    }
}
