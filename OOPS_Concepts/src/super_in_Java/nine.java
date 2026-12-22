package super_in_Java;

public class nine {

	public static void main(String[] args) {
		dog d=new dog();
	}

}
class animal
{
	animal()
	{
		System.out.println("animal is created");
	}
}
class dog extends animal
{
	dog()
	{
		super();
		System.out.println("dog is created");
	}
}