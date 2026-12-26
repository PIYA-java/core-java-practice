package covarient_return_type;

public class third {

	public static void main(String[] args) {
		student s=new student();
		student result=s.getperson();
		System.out.println(result);
	}

}
class person
{
	person getperson()
	{
		System.out.println("person");
		return new person();
	}

	@Override
	public String toString() {
		return "person []";
	}
	
}
class student extends person
{
	student getperson()
	{
		System.out.println("student");
		return new student();
	}

	@Override
	public String toString() {
		return "student []";
	}
	
}