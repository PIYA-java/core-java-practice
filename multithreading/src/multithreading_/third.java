package multithreading_;

public class third {

	public static void main(String[] args) {
//		int num=0;
//		for(int i=1;i<5001;i++)
//		{
//			num++;
//		}
//		for(int i=1;i<5001;i++)
//		{
//			num++;
//		}
//		System.out.println(num);
		
		students stud=new students();
		for(int i=1;i<5001;i++)
		{
			stud.increment(i);
		}
		for(int i=1;i<5001;i++)
		{
			stud.increment(i);
		}
System.out.println(stud.get());
				

	}

}
class students
{
	int id=0;
	public void increment(int id)
	{
		this.id++;
	}
	public int get()
	{
		return this.id;
	}
}
