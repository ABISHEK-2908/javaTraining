/*public class funexp 
{
     
        int a =10;
        int b =20;
    void sum()
    {
       System.out.println(a+b);
    }
    public static void main(String[] args) 
    {
        funexp obj1 = new funexp();
        obj1.sum();
    }
} */

public class funexp
{
    int apple_price=20;
    int count =5;

    void total_money()
    {
        System.out.println(count * apple_price);
    }
   public static void main(String[] args) 
   {
     funexp obj = new funexp();
     obj.total_money();  
   }
}
