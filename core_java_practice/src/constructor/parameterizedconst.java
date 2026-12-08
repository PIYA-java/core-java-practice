package constructor;

public class parameterizedconst {

	public static void main(String[] args) {
		student2 s=new student2(101,"Priyanka");
		System.out.println(s.id);
		System.out.println(s.name);

	}

}
class student2
{
	int id;
	String name;
	student2(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
}