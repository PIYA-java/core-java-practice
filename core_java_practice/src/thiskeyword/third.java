package thiskeyword;

public class third {

	public static void main(String[] args) {
		students s=new students();
				s.study();
		s.exam();

	}

}
class students
{
	void study()
	{
		System.out.println("student studying");
	}
	void exam()
	{
		this.study();
		System.out.println("student is giving exam");
	}
}