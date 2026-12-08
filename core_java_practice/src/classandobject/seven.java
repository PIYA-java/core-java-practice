package classandobject;

public class seven {

	public static void main(String[] args) {
		dog d=new dog();
		d.name="Tommy";
		d.age=3;
		d.display();
		System.out.println("Dog is barking ...");

	}

}
class dog
{
	String name;
	int age;
	void display()
	{
		System.out.println("Name ="+name);
		System.out.println("Age ="+age);
	}
}

	