package polymorphism;

public class four {

	public static void main(String[] args) {
		employee e=new employee();
		e.salary(10000);
		e.salary(10000, 5000);
		e.salary(10000, 5000, 3000);

	}

}
class employee
{
	void salary(int basic)
	{
		System.out.println("Basic Salary ="+basic);
		
	}
	void salary(int basic,int bonus)
	{
		System.out.println("Total salary ="+(basic+bonus));
	}
	void salary(int basic,int bonus,int allowance)
	{
		System.out.println("Total salary ="+(basic+bonus+allowance));
	}
}