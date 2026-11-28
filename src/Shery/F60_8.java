import java.util.Scanner;

public class F60_8 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        int p = sc.nextInt();

        System.out.print("Enter the intrest (in percentage): ");
        int r = sc.nextInt();

        System.out.print("Enter the time (in years): ");
        int t = sc.nextInt();

        float si = (p*r*t)/100;

        System.out.print("Simple intrest: " + si);
    }
}
