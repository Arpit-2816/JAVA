package Shery;

import java.util.Scanner;

public class F60_5 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the temperature in celsius: ");
        int temp = sc.nextInt();

        float fahrenheit = (temp * 9/5) + 32;
        System.out.print("Temperature in fahrenheit is: " + fahrenheit);
    }
}
