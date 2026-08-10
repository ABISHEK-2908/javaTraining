import java.util.Scanner;
public class elec 
{
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       System.out.print("enter unit to gen amout : ");
       int unit = sc.nextInt();
       
       double finalamount = bill(unit);
       System.out.print("the current bill is : "+ finalamount);
       
    }
   static double  bill(int unit) 
   {
       Scanner sc = new Scanner(System.in);
       //int num = sc.nextInt();
       double value =0;

       if(unit<=100)
       {
        value =0;
       }

       if(unit>=100 && unit <=200)
       {
        value = (100*0) + (unit-100*4.70);
       }

       if(unit>=200)
       {
        value =(100*0)+(100*4.70)+((unit-200)*6.30);
       }
       return value;
   }

}
