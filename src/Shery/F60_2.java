package Shery;

import java.util.Scanner;

public class F60_2 {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter the height of a rectangle: ");
       int height = sc.nextInt();

       System.out.print("Enter the width of a rectangle: ");
       int width = sc.nextInt();

       int perimeter = 2*(height+width);

       System.out.print("The perimeter of a recatngle is: " + perimeter);
    }
}
