
class SavingsAccount 
{
    String holderName = "abishek";
    double balance = 50000;
}
class WithdrawAccount extends SavingsAccount 
{
    double withdrawn = 1000;

    void showWithdraw() 
    {
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Withdrawn: " + withdrawn);
    }
}
class InterestAccount extends SavingsAccount 
{
    double interest = 500;

    void showInterest() 
    {
        System.out.println("Interest: " + interest);
    }
}
public class bank 
{
    public static void main(String[] args) 
    {
        WithdrawAccount obj1 = new WithdrawAccount();
        obj1.showWithdraw();

        System.out.println("-----------------");

        InterestAccount obj2 = new InterestAccount();
        obj2.showInterest();
    }
}

