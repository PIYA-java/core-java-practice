package GetterSetter;

public class third {

	public static void main(String[] args) {
		BA ba=new BA();
		ba.setName("Priyanka");
ba.setBalance(22098.89);

System.out.println("Name :"+ba.getName());
System.out.println("Age :"+ba.getBalance());

}

}
class BA
{
private String name;
private double balance;;
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return name;
}
public void setBalance(double balance)
{
	if(balance>=0)
	{
		this.balance=balance;

	}
}
public double getBalance()
{
return balance;
}
}