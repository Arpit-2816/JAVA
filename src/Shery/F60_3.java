package Shery;

import java.util.Scanner;

public class F60_3 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius of a circle: ");
        int radius = sc.nextInt();

        double perimeter = 2*3.14*radius;

        double area = 3.14*radius*radius;

        System.out.println("The area of a circle is :" + area);
        System.out.println("The perimeter of ac circle is: "+ perimeter);
    }
}
