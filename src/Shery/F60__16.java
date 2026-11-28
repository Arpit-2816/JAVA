package Shery;

import java.util.Scanner;

public class F60__16 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the marks of mathematics: ");
        int math = sc.nextInt();

        System.out.print("Enter the marks of science: ");
        int science = sc.nextInt();

        System.out.print("Enter the marks of english: ");
        int english = sc.nextInt();

        System.out.print("Enter the marks of hindi: ");
        int hindi = sc.nextInt();

        double percentage = (math+science+english+hindi)/4.0;

        if(percentage>75)
        {
            System.out.print("Congratulations you have passed the exam with A grade "+percentage+"%");
        }
        else if (percentage<=75 && percentage>=55) {
            System.out.print("Great you have passed the exam with B grade "+percentage+"%");
        }
        else if (percentage<=55 && percentage>=45) {
            System.out.print("You have passed the exam with C grade "+percentage+"%");
        }
        else if (percentage<=45 && percentage>=35) {
            System.out.print("You have passed the exam with D grade "+percentage+"%");
        }
        else  {
            System.out.print("Sorry, you have failed the exam with F grade "+percentage+"%");
        }
    }
}
