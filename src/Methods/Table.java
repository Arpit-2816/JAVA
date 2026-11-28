package Methods;

import java.util.Scanner;

public class Table {

    static void mult(int n)
    {
        int pr;
        for (int i=1; i<=10; i++)
        {
            pr = n*i;
            System.out.println(n+ " X "+ i +" = "+pr);
        }

    }

    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter the value of n: ");
      int n = sc.nextInt();

      mult(n);
    }
}
