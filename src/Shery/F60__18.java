package Shery;

import java.util.Scanner;

public class F60__18 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the character: ");
        char ch =sc.next().charAt(0);

        if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' ){
            System.out.print(ch+" is a vowel");
        }
        else{
            System.out.print(ch + " is a constant");
        }
    }
}
