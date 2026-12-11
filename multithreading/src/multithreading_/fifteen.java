package multithreading_;

public class fifteen {

	public static void main(String[] args) throws InterruptedException {
		BankAccount account = new BankAccount();

        Thread t1 = new Thread(() ->
        {
            account.withdraw(700);
        }, "Thread 1");

        Thread t2 = new Thread(() ->
        {
            account.withdraw(700);
        }, "Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: " + account.balance);
    }
}
	
		class BankAccount
		{
		    int balance = 1000;

		    synchronized void withdraw(int amount)
		    {
		        String name = Thread.currentThread().getName();

		        if(balance >= amount)
		        {
		            System.out.println(name + " is withdrawing money");

		            balance = balance - amount;

		            System.out.println(name + " withdrawal successful");
		            System.out.println("Remaining balance: " + balance);
		        }
		        else
		        {
		            System.out.println(name + " insufficient balance");
		        }
		    }
		}

				        