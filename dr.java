import java.util.Scanner;
public class dr 
{
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        //for(int i=a;i<a.length();i++)
        a = a%10;
        if(a!=0)
        {
          System.out.println("true");
        }else
        {
            System.out.println("false");
        }
        
     }
    
}
