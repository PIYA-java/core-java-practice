package final_method;

public class second {

	public static void main(String[] args) {
		dog d=new dog();
		d.eat();

	}

}
class animal
{
	final void eat()
	{
		System.out.println("animal eats food");
	}
}
class dog extends animal
{
//	final void eat()
//	{
//		System.out.println("we cannot override it because final method");
//	}
}