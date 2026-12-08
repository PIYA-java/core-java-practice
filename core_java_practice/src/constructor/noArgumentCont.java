package constructor;

public class noArgumentCont {

	public static void main(String[] args) {
		student1 s=new student1();
		System.out.println(s.id);
		System.out.println(s.name);

	}

}
class student1
{
	int id;
	String name;
	student1()
	{
		id=101;
		name="Priyanka";
	}
}