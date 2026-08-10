import java.util.*;
public class fact 
{
    public static void main(String[] args) 
    {
        int asn1 = fact();
        System.out.println("fact : "+ asn1);
        
    }
    static int fact()
    {
        Scanner sc = new Scanner(System.in);
        int num1= sc.nextInt();
        int ans =1;
        for(int i=1;i<=num1;i++)
        {
                ans =ans*i;
        }
       return ans;
    }

}
