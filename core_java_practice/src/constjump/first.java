package constjump;

public class first {

	public static void main(String[] args) {
		student s=new student();
		s.display();
	}

}
class student 
{
	int id;
	String name;
	student()
	{
		this(101);
		System.out.println("Default constructor");
	
	}
	student(int id)
	{
		this(id,"Priyanka");
		System.out.println("One parameterized constructor");
		
	}
	student(int id,String name)
	{
		this.id=id;
		this.name=name;
		System.out.println("Two parameterized constructor");
	}
	void display()
	{
		System.out.println("ID :"+id);
		System.out.println("NAME :"+name);
	}
}