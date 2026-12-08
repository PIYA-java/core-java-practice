package variablesInJava;

public class seven {

	public static void main(String[] args) {
		// Two objects
student2 stud=new student2();
stud.name="Priya";
student2 stud2=new student2();
stud2.name="Rahul";
stud.display();
stud2.display();
}

}
class student2
{
	String name;
	static String clg="ABC";
	void display()
	{
		int age=20;
		System.out.println(name);
		System.out.println(clg);
		System.out.println(age);
	}
}