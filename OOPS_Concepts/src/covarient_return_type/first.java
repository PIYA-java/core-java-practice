package covarient_return_type;

public class first {

	public static void main(String[] args) {
		dog d=new dog();
		dog result=d.getanimal();
		System.out.println(result);

	}

}
class animal
{
	animal getanimal()
	{
		System.out.println("animal method");
		return new animal();
	}
}
class dog extends animal
{
	dog getanimal()
	{
		System.out.println("dog method");
		return new dog();
	}

	@Override
	public String toString() {
		return "dog []";
	}
	
}