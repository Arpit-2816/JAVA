package Shery;

import java.util.Scanner;

public class F60__15 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if(age<18)
        {
            System.out.print("You can't vote ");
        }
        else{
            System.out.print("You can vote");
        }
    }
}
