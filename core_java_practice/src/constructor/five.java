package constructor;

public class five {

	public static void main(String[] args) {
		employee e=new employee(101,"Priyanka",35000);
		e.display();

	}

}
class employee
{
	int id;
	String name;
	double salary;
	employee(int i,String n,double s)
	{
		id=i;
		name=n;
		salary=s;
	}
	void display()
	{
		System.out.println("ID :"+id);
		System.out.println("Name :"+name);
		System.out.println("Salary :"+salary);
	}
}