package hashcode;

public class third {

	public static void main(String[] args) {
		Stud s=new Stud(101);
System.out.println(s.hashCode());
	}

}
class Stud
{
	int id;
	Stud(int id)
	{
		this.id=id;
	}
	public int hashCode()
	{
		return id;
	}
}
