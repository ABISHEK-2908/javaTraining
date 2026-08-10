public class sumprime 
{
    public static void main(String[] args) 
    {
        int n = 10; 
        int sum = 0;
        for (int i = 2; i <= n; i++) 
        {
            boolean isPrime = true;
            for (int j = 2; j < i; j++) 
            {
                if (i % j == 0) 
                {
                    isPrime = false;
                    break;
                }
            }    
            if (isPrime) 
            {
                sum += i;
            }
        }      
        System.out.println("The sum of prime numbers up to " + n + " is: " + sum);
    }
}

