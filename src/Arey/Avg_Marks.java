package Arey;

import java.util.Arrays;
import java.util.Scanner;

public class Avg_Marks {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the total no of students: ");
        int n = sc.nextInt();

        int sum = 0;

        System.out.print("Enter the marks of student in phy: ");
        int[] phy = new int[6];
        for (int i = 0; i<phy.length; i++)
        {
            phy[i]= sc.nextInt();
        }
        System.out.println("Marks of students: "+Arrays.toString(phy));

        for (int element:phy)
        {
            sum = sum+ element;
        }

        int result = sum/n;
        System.out.print("The average marks of all students in phy: "+ result);
    }
}
