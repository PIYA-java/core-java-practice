package Method_Hiding;

public class first {

	public static void main(String[] args) {
		
college c=new student();
c.show();
student s=new student();
s.show();
	}

}
class college
{
	static void show()
	{
		System.out.println("college information");
	}
}
class student extends college
{
	static void show()
	{
		System.out.println("student information");
	}
}