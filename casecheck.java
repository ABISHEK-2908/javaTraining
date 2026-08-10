
import java.util.Scanner;

public class casecheck
{
    public static void main(String[] args) 
    {
      Scanner number = new Scanner(System.in);
      int n= number.nextInt();
      int num0 = 0;
      int num1 =1;
      int temp=0;
      for(int i=2;i<=n;i++)
      {
         temp = num0+num1;
            num0 = num1;
            num1 = temp;
      }
      System.out.println(num1);
    }
}
