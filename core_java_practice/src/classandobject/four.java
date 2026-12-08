package classandobject;

public class four {

	public static void main(String[] args) {
		employee e=new employee();
		e.name="Priyanka";
		e.salary=90000;
		e.display();

	}

}
class employee
{
	String name;
	int salary;
	void display()
	{
		System.out.println("Name ="+name);
		System.out.println("Salary ="+salary);
	}
}

	


