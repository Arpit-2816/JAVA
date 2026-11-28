package Shery;

import java.util.Scanner;

public class F60_6 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter speed in kmph:");
        int kmph = sc.nextInt();

        float mph = kmph * 0.621371f;

        System.out.print("Speed in Mph is: " + mph);
    }
}
