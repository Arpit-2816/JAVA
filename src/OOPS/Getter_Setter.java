package OOPS;

class MyEmployee{

   private String name;
   private int id;

    public String getName()
    {
       return name;
    }

    public void setName(String n)
    {
        name = n;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int i)
    {
        id = i;
    }

}
public class Getter_Setter {

    public static void main(String[] args)
    {
        MyEmployee det = new MyEmployee();

        det.setName("Shivani");
        det.setId(16);

        System.out.println(det.getName());
        System.out.println(det.getId());
    }
}
