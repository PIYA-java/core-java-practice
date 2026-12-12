package constjump;

public class two {

	public static void main(String[] args) {
		employee e=new employee();
		e.display();
	}

}
class employee
{
	int id;
	String name;
	double salary;
	employee()
	{
		this(101);
		System.out.println("Default constructor");
	
	}
	employee(int id)
	{
		this(id,"Priyanka");
		System.out.println("One parameterized constructor");
		
	}
	employee(int id,String name)
	{
		this(id,name,86000);
		System.out.println("Two parameterized constructor");
	}
	employee(int id, String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	void display()
	{
		System.out.println("ID :"+id);
		System.out.println("NAME :"+name);
		System.out.println("SALARY :"+salary);
	


	}

}
