package super_in_Java;

public class second {

	public static void main(String[] args) {
		child1 c=new child1();
		c.show();

	}

}
class parent1
{
	int salary=20000;
}class child1 extends parent1
{
	int salary=30000;
	void show()
	{
		System.out.println("child salary :"+salary);
		System.out.println("Parenr salary :"+super.salary);
	}
	{
		
	}
}