import java.util.Scanner;
public class reverse
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp =0;
        int count =0;
        while(num>0)
        {
           int digit = num%10;
           count = digit;
           temp = temp*10+count;
           num = num/10;     
        }
        System.out.println(temp);
    } 
}
