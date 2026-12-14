package Encapsulation;

public class second {

	public static void main(String[] args) {
		BankAC b=new BankAC();
		b.setAccNo(123456789);
		b.setBalance(50000);
		System.out.println("A/C No :"+b.getAccNo());
		System.out.println("Balance :"+b.getBalance());

	}

}
class BankAC
{
	private long AccNo;
	private double balance;
	public void setAccNo(long AccNo)
	{
		this.AccNo=AccNo;
	}
	public long getAccNo()
	{
		return AccNo;
	}
	public void setBalance(double balance)
	{
		this.balance=balance;
	}
	public double getBalance()
	{
		return balance;
	}
	
}