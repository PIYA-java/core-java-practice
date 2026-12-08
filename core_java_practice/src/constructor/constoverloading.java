package constructor;

public class constoverloading {

	public static void main(String[] args) {
		student3 s1=new student3();
		student3 s2=new student3(102);
		student3 s3=new student3(103,"Rahul");
		
		System.out.println(s1.id+" "+s1.name);
		System.out.println(s2.id+" "+s2.name);
		System.out.println(s3.id+" "+s3.name);

	}

}
class student3 
{
	int id;
	String name;
	student3()
	{
		id=101;
		name="Priyanka";
	}
	student3(int i)
	{
		id=i;
		name="unknown";
	}
	student3(int i,String n)
	{
		id=i;
		name=n;
	}
}