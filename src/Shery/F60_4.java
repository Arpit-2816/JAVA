package Shery;

import java.util.Scanner;

public class F60_4 {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the base of a triangle: ");
        int base = sc.nextInt();

        System.out.print("Enter the height of a triangle: ");
        int height = sc.nextInt();

        float area = 0.5f * base * height ;

        System.out.print("The area of a triangle is : " + area + " sq unit");
    }
}
