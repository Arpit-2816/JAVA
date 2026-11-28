package Arey;

public class Sum_Of_Float {
    public static void main(String[] args)
    {
        Float[] arr = {16.3f,28.4f,19.3f,21.3f,17.4f,3.2f,1.1f};
        float sum = 0;

        for(int i=0;i<arr.length;i++)
        {
            sum = sum + arr[i];
        }
        System.out.print("Sum of array is: "+sum);
    }
}
