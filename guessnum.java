import java.util.*;
public class guessnum 
{
    public static void main(String[] args) 
    {
       Scanner sc = new Scanner(System.in);
       Random random = new Random();

       int secnum = random.nextInt(100)+1;
       
       int usernumguess ;
       do
       {
            //int usernumguess = sc.nextInt();
            System.out.println("enter the guessing number: ");
            usernumguess = sc.nextInt();
            if(usernumguess<secnum)
            {
                System.out.println("low");
            }

            if(usernumguess>secnum)
            {
                System.out.println("high");
            }

            if(usernumguess==secnum)
            {
                System.out.println("congrats u got it");
            } 
        }while(usernumguess != secnum);
    }
 }

