package Shery;

import java.util.Scanner;

public class F60__21 {
    public static void  main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the height (in cm): ");
        int height = sc.nextInt();

        if(height<=150)
        {
            System.out.print("You fall in the category of dwarf");
        }
        else if (height>=150 && height<=200)
        {
            System.out.print("You fall in the category of average");
        }
        else
        {
            System.out.print("You fall in the category of Tall");
        }
    }
}
