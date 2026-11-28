import java.util.*;
public class maxmin
{
public static void main(String args[])
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the first number : ");
       int a = sc.nextInt();
       System.out.println("Enter the second number : ");
       int b = sc.nextInt();
       System.out.println("Enter the third number : ");
       int c = sc.nextInt();

       int largest = max(a, b, c);
       int smallest = min(a, b, c);
       System.out.println("The largest number is : " + largest);    
       System.out.println("The smallest number is : " + smallest);
    }
    static int max(int a, int b, int c)
    {
        int max =0;
        if(a>b && a>c)
        {
            max = a;
        }
        else if(b>c && b>c)
        {
            max = b;
        }
        else 
        {
            max =c;
        }
        return max;
    }
    static int min(int a, int b, int c)
    {
        int min =0;
        if(a<b && a<c)
        {
            min = a;
        }
        else if(b<c && b<a)
        {
            min = b;
        }
        else 
        {
            min =c;
        }
        return min;
    }
}

