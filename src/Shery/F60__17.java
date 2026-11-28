package Shery;

import java.util.Scanner;

public class F60__17 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Cost price: ");
        int cp = sc.nextInt();

        System.out.print("Enter the Selling price: ");
        int sp = sc.nextInt();



        if(sp>cp){
            int profit = sp - cp;
            System.out.print("The Seller got the profit of "+profit);
        }
        else if(sp<cp)
        {
            int loss = cp - sp;
            System.out.print("The Seller got the loss of "+loss);
        }
        else if(sp==cp)
        {
            System.out.print("Neither profit nor loss");
        }
    }
}
