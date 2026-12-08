package classandobject;

public class eleven {

	public static void main(String[] args) {
		bankAccount ba=new bankAccount();
		ba.name="Priyanka";
		ba.balance=89000;
		ba.deposite(100000);
		ba.display();

	}

}
class bankAccount
{
	String name;
	int balance;
	void deposite(int ammount)
	{
		balance=balance+ammount;
	}
	void display()
	{
		System.out.println("Name ="+name);
		System.out.println("Balance ="+balance);
	}
}
