package OOPS;

import java.util.Scanner;

class Square
{
   int si;

   public int side()
   {
       return si;
   }

   public int peri()
   {
       return 4*si;
   }

   public int area()
   {
       return si*si;
   }
}
public class Squ {
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       Square cal = new Square();

       System.out.print("Enter the value of side: ");
       cal.si =sc.nextInt();
       System.out.println("The perimeter of a square is: " + cal.peri());
       System.out.println("The area of a square is: " + cal.area());
    }
}
