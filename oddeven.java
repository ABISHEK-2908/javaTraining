import java.util.Scanner;
public class oddeven 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        String result = mymethod(num);
        System.out.println(result);
    }
    static String mymethod(int num)
    {
        if(num%2==0)
        {
            return "even";
        }
        else
        {
            return "odd";
        }
    }
}

