package OOPS;

import java.util.Scanner;

class Rectangle{

    int len;
    int bre;

    public int area()
    {
        return len * bre;
    }

    public int peri()
    {
        return 2*(len+bre);
    }
}
public class Rec {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Rectangle cal = new Rectangle();

        System.out.print("Enter the length of a rectangle: ");
        cal.len = sc.nextInt();
        System.out.print("Enter the breadth of a rectangle: ");
        cal.bre = sc.nextInt();

        System.out.print("The area of a recatngle is: "+ cal.area());
        System.out.println();
        System.out.print("The perimeter of a recatngle is: "+ cal.peri());
    }
}
