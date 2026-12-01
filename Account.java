
package transaction;

public class Account
{
    int AccountNumber;
    double Balance;

    public Account(int accno, double bal)
    {
        AccountNumber = accno;
        Balance = bal;
    }

    public void deposit(double amount)
    {
        Balance = Balance + amount;
        System.out.println("Amount Deposited: Rs. " + amount);
    }

    public void withdraw(double amount)
    {
        if(amount <= Balance)
        {
            Balance = Balance - amount;
            System.out.println("Amount Withdrawn: Rs. " + amount);
        }
        else
        {
            System.out.println("Insufficient Balance");
        }
    }

    public double getBalance()
    {
        return Balance;
    }

    public int getAccountNumber()
    {
        return AccountNumber;
    }
}
