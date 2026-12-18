package hashcode;

public class first {

	public static void main(String[] args) {
		students s=new students();
		System.out.println(s.hashCode());

	}

}
class students
{
	public int hashCode()
	{
		return 100;
	}
}