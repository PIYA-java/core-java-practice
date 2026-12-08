package variablesInJava;

public class four {

	public static void main(String[] args) {
		// Local+Instance+static variable
employee emp=new employee();
emp.display();
	}

}
class employee
{
	String name="Priyanka";
	static String company="Infosys";
	void display()
	{
		int salary=56000;
		System.out.println("Name :"+name);
		System.out.println("Company Name :"+company);
		System.out.println("Salary :"+salary);
	}
}