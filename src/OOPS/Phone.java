package OOPS;

class Cellphone
{
 public void ringing()
 {
     System.out.println("Pick up the call Your phone is ringing");
 }

 public void vibrating()
 {
     System.out.println("Your phone is vibrating");
 }

}

public class Phone {
    public static void main(String[] args)
    {
        Cellphone mobile = new Cellphone();

        mobile.ringing();
        mobile.vibrating();
    }
}
