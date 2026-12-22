package super_in_Java;

public class eight {

	public static void main(String[] args) {
	student s=new student();
	
	}

}
class person
{
	person()
	{
	System.out.println("person constructor");	
	}
}
class student extends person
{
	student()
	{
		super();
		System.out.println("students constructor");
	}
}