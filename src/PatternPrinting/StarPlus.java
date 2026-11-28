package PatternPrinting;

import java.util.Scanner;

public class StarPlus {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of row: ");
        int row = sc.nextInt();

        System.out.print("Enter the number of column: ");
        int col = sc.nextInt();

        for(int i=1; i<=row; i++)
        {
            for(int j=1; j<=col; j++)
            {
                if(i==row+1-i || j==col+1-j)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

}
