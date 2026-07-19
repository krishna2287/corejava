public class Account
{
    private int account;
    private int balance;

    public Account (int account, int balance)
    {
        this.account = account;
        this.balance = balance;
    }

    public void deposit (int amount) throws InvalidAmountException
    {
        balance += amount;
        //if (amount < 0)
            //throw new InvalidAmountException();
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {

    }


    public void checkBalance()
    {
        System.out.println("Balance is " + balance);
    }

    public int getBalance()
    {
        return balance;
    }

    public int getAccount() {
        return account;
    }

    public void setBalance(int balance)
    {
        this.balance = balance;
    }
}
