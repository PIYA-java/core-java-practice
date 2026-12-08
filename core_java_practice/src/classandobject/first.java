package classandobject;

public class first {

	public static void main(String[] args) {
		student s1=new student();
		s1.name="Priya";
		s1.age=30;
		s1.display();

	}

}
class student
{
	String name;
	int age;
	void display()
	{
	System.out.println("Name ="+name);
	System.out.println("Age ="+age);
	}
}