class Addition 
{
    void operation() 
    {
        int a = 20, b = 10;
        System.out.println("Addition = " + (a + b));
    }
}

class Subtraction extends Addition 
{
    void operation() 
    {
        int a = 20, b = 10;
        System.out.println("Subtraction = " + (a - b));
    }
}

class Multiplication extends Subtraction 
{
    void operation() 
    {
        int a = 20, b = 10;
        System.out.println("Multiplication = " + (a * b));
    }
}

class Division extends Multiplication 
{
    void operation() 
    {
        int a = 20, b = 10;
        System.out.println("Division = " + (a / b));
    }
}

class Modulus extends Division 
{
    void operation() 
    {
        int a = 20, b = 10;
        System.out.println("Modulus = " + (a % b));
    }
}

public class ari 
{
    public static void main(String[] args) 
    {

        new Addition().operation();
        new Subtraction().operation();
        new Multiplication().operation();
        new Division().operation();
        new Modulus().operation();
    }
}
