import java.util.Scanner;
public class largest 
{
    public static void main(String[] args) 
    {
        Scanner number = new Scanner(System.in);
        int num1 = number.nextInt();
        int num2 = number.nextInt();
        int num3 = number.nextInt();

        int maxi = num1;
        if(num2 > num1)
        {
            maxi = num2;
        }
        if(num3 > maxi)
        {
            maxi = num3;
        }
        System.out.println("The largest number is: " + maxi);
    }
}
