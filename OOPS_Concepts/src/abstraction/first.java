package abstraction;

public class first {

	public static void main(String[] args) {
		developer d=new developer("Priyanka");
		d.display();
		d.calculatesalary();

	}

}
abstract class employee
{
	String name;

	public employee(String name) {
		super();
		this.name = name;
	}
	abstract void calculatesalary();
	
	void display() {
		System.out.println("employee name ="+name);
	}
}
class developer extends employee
{
	developer(String name)
	{
		super(name);
	}
	void calculatesalary() {
		System.out.println("developer salary=78000");
	}
}