import java.util.*;
public class avgNnum 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        double num = sc.nextInt();

        double finalavg = avg((int)num);
        System.out.println(finalavg);

    }

    static double avg(int num) 
    {
        int temp =0;
        for(int i=1;i<=num;i++)
        {
            temp+=i;
            System.out.println(i);
        }
        double ans=0;
        ans = (double)temp/num;
        return ans;
    }
}
