import java.util.Scanner;
public class repeatcount 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int tar = sc.nextInt();
        int count =0;
        while(num>0)
        {
           int digit = num%10;
           if(digit==tar)
           {
            count++;
           }
           num = num/10;
        }
        System.err.println(count);
    }
}
