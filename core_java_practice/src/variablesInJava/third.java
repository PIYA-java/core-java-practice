package variablesInJava;

public class third {

	public static void main(String[] args) {
		// static variable
student s=new student();
s.display();
	}

}
class student
{
	static String clgs="ABC College";
	void display()
	{
		System.out.println("College="+clgs);
	}
}