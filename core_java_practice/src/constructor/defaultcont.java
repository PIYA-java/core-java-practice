package constructor;

public class defaultcont {

	public static void main(String[] args) {
		
student s=new student();
System.out.println(s.id);
System.out.println(s.name);
	}

}
class student
{
	int id;
	String name;
}