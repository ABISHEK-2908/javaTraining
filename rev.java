import java.util.Scanner;
public class rev
{
   public static void main(String[] args) 
   {
       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
       for(int i=num;i>=1;i--)
       {
        for(int j=1;j<=num;j++)
        {
          System.out.print(j);
        }
        System.out.println();
       }
   }
}