public class Savings extends Account
{
    public Savings (int account, int balance)

    {
        super(account, balance);
    }

    public void withdraw (int amount) throws InsufficientBalanceException, InvalidAmountException
    {
        if (amount <= 0)
        {
            throw new InvalidAmountException("Invalid Amount Entered");
        }

        if(super.getBalance() - amount < 1000)
        {
            throw new InsufficientBalanceException("Minimum Balance has to be 1000");
        }

        super.setBalance(super.getBalance() - amount);
    }
}
