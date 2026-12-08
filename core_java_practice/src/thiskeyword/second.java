package thiskeyword;

public class second {

	public static void main(String[] args) {
		employee e=new employee(101,"Rahul");
		e.display();
		

	}

}
class employee
{
	int id;
	String name;
	employee(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	void display()
	{
		System.out.println("ID :"+id);
		System.out.println("name :"+name);
	}
}
