package variablesInJava;

public class second {

	public static void main(String[] args) {
		stud s=new stud();
		s.display();
	}

}
class stud
{
	// instance variable
	
			int age=20;
			String name="Priya";
			public void display()
			{
				System.out.println("Name :"+name);
				System.out.println("Age :"+age);
			}
}
