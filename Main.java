
import transaction.Account;
import reports.TransactionReport;

class Main
{
    public static void main(String args[])
    {
        Account a = new Account(101, 5000);

        System.out.println("Account Number: " + a.getAccountNumber());
        System.out.println("Initial Balance: Rs. " + a.getBalance());

        a.deposit(2000);

        a.withdraw(1000);

        a.withdraw(8000);

        TransactionReport r = new TransactionReport();
        r.generateReport(a);
    }
}
