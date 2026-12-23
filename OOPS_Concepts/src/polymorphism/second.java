package polymorphism;

public class second {

	public static void main(String[] args) {
		student s=new student();
		s.display("Priyanka");
		s.display("Piya",23);
		s.display("Riya", 30, 90);

	}

}
class student
{
	void display(String name)
	{
		System.out.println("Name ="+name);
	}
	void display(String name,int age)
	{
		System.out.println("Name ="+name);
		System.out.println("Age ="+age);
	}
	void display(String name,int age,double marks)
	{
		System.out.println("Name ="+name);
		System.out.println("Age ="+age);
		System.out.println("Marks ="+marks);
	}
}