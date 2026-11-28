package Shery;

import java.util.Scanner;

public class F60_10 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the total distance travelled (in km): ");
        int distance = sc.nextInt();

        System.out.print("Enter fuel Spent(in litres): ");
        float spent = sc.nextFloat();

        float avg = distance/spent;

        System.out.print("Bikes average consumption:"+ avg + " km/l ");
    }
}


// SPACE STONE ACHIEVED