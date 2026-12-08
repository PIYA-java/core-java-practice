package constructor;

public class four {

	public static void main(String[] args) {
		student4 s=new student4(101,"Amit");
		student4 s2=new student4(102,"Rahul",86);
		
		System.out.println(s.id+" "+s.name);
		System.out.println(s2.id+" "+s2.name+" "+s2.marks);

	}

}
class student4
{
	int id;
	String name;
	int marks;
	student4(int i,String n)
	{
		id=i;
		name=n;
	}
	student4(int i,String n,int m)
	{
		id=i;
		name=n;
		marks=m;
	}
}