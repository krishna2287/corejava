import java.util.HashMap;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InvalidAmountException, InsufficientBalanceException {
        HashMap<Integer, Account> accounts = new HashMap<>();

        Savings s1 = new Savings(1, 6000);
        Current c1 = new Current(2, 2000);

        accounts.put(s1.getAccount(), s1);
        accounts.put(c1.getAccount(), c1);

        while (true)
        {
            System.out.println("Please select option ");
            System.out.println("1. Withdraw ");
            System.out.println("2. Deposit ");
            System.out.println("3. Check Balance ");

            Scanner fc = new Scanner (System.in);
            int answer;
            answer = fc.nextInt();

            switch(answer)
            {
                case 1:
                    System.out.println("Please enter your account number ");
                    int accountNumber;
                    accountNumber = fc.nextInt();

                    Account a = accounts.get(accountNumber);
                    System.out.println("Please enter withdraw amount");
                    int withdrawAmount;
                    withdrawAmount = fc.nextInt();
                    if (withdrawAmount < 1)
                    {
                        System.out.println("Invalid withdraw amount");
                        break;
                    }


                    if (a instanceof Savings)
                    {
                        Savings s = (Savings) a;
                        s.withdraw(withdrawAmount);
                    }
                    else if (a instanceof Current)
                    {
                        Current c = (Current) a;
                        c.withdraw(withdrawAmount);
                    }

                    try
                    {
                        System.out.println(a.getBalance());
                    }
                    catch (NullPointerException npe)
                    {
                        System.out.println("Account Number does not exist");
                    }

                    break;

                case 2:
                    System.out.println("Please enter account number :");
                    accountNumber = fc.nextInt();
                    Account aa = accounts.get(accountNumber);

                    System.out.println("Please enter deposit amount");
                    int depositAmount;
                    depositAmount = fc.nextInt();
                    if (depositAmount < 1)
                    {
                        System.out.println("Invalid withdraw amount");
                        break;
                    }

                    if(aa instanceof Savings)
                    {
                        Savings s = (Savings) aa;
                        s.deposit(50);
                    }
                    else if (aa instanceof Current)
                    {
                        Current c = (Current) aa;
                        c.deposit(50);
                    }

                    try
                    {
                        System.out.println(aa.getBalance());
                    }
                    catch (NullPointerException npe)
                    {
                        System.out.println("Account does not exist");
                    }
                    break;

                case 3:
                    System.out.println("Please enter account number :");
                    accountNumber = fc.nextInt();
                    Account aaa = accounts.get(accountNumber);

                    try
                    {
                        aaa.checkBalance();
                    }
                    catch (NullPointerException npe)
                    {
                        System.out.println("Account does not exist");
                    }
                    break;

                default:
                    System.out.println("Please enter a valid answer ");
            }
        }
    }
}