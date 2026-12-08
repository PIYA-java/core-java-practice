package classandobject;

public class nine {

	public static void main(String[] args) {
		student1 s=new student1();
		student1 s2=new student1();
		s.name="Amit";
		s2.name="Priya";
		s.mark=80;
		s2.mark=98;
		s.display();
s2.display();
	}

}
class student1
{
	String name;
	int mark;
	void display()
	{
		System.out.println("Name ="+name+" , Marks ="+mark);
		
	}
}