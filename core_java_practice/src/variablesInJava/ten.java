package variablesInJava;

public class ten {

	public static void main(String[] args) {
		//variable+method
		//int x=10;
		Bank b=new Bank();
		b.display();
		int x=b.getBalance();
		System.out.println("Balance :"+x);
		b.deposit(5000);
		Bank.showBank();
		int i=Bank.getInterest();
		System.out.println("Interest :"+i);
		//System.out.println("Local x="+x);

			}

		}
		class Bank
		{
			String customer_name="Priya";
			int balance=50000;;
			static String bankName="SBI";
			void display()
			{
				int AccountNumber=1234;
				System.out.println("Customer Name:"+customer_name);
				System.out.println("Balance :"+balance);
				System.out.println("Account Number :"+AccountNumber);
				System.out.println("Bank :"+bankName);
			}
							
			
			public int getBalance() {
				return balance;
			}
			public void deposit(int amount)
			{
				balance=balance+amount;
				System.out.println("New Balance :"+balance);
			}
			static void showBank()
			{
				System.out.println("Bank Name :"+bankName);
			}
			static int getInterest()
			{
				int interest=500;
				return interest;
			}
			
		}