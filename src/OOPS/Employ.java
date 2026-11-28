package OOPS;

class Employee
{
 String name;
 int salary;

 public int getsalary()
 {
    return salary;
 }

 public String getName()
 {
    return name;
 }

 public void setName(String n)
 {
     name = n;
 }

}

public class Employ {
    public static void main(String[] args)
    {
        Employee arpit = new Employee();

        arpit.setName("Gaurav");
        arpit.salary=2000000;
        System.out.println(arpit.getName());
        System.out.println(arpit.getsalary());
    }
}
