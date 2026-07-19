public class Current extends Account
{
    public Current (int account, int balance)

    {
        super(account, balance);
    }

    public void withdraw (int amount) throws InvalidAmountException, InsufficientBalanceException
    {
        if (amount <= 0)
        {
            throw new InvalidAmountException("Invalid Amount");
        }

        if (super.getBalance() - amount < -5000)
        {
            throw new InsufficientBalanceException("Overdraft Limit Exceeding 5000");
        }

        super.setBalance(super.getBalance() - amount);

    }

}
