package PatternPrinting;

import java.util.Scanner;

public class AlphaNumericTriangle
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for(int i=1; i<=n; i++)
        {

           if(i%2!=0)
           {
               for(int j=1; j<=i; j++)
               {
                   System.out.print(j+" ");
               }

           }

           else
           {
               for(int a=1; a<=i; a++)
               {
                   System.out.print((char)(a+64)+" ");
               }
           }

            System.out.println();
        }

    }

}
