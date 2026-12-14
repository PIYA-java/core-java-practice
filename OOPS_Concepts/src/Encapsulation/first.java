package Encapsulation;

public class first {

	public static void main(String[] args) {
		student s=new student();
		s.setRollNo(101);
		s.setName("Priyanka");
		System.out.println("Roll No :"+s.getRollNo());
		System.out.println("Name :"+s.GetName());
	}

}
class student
{
	private int rollNo;
	private String name;
	public void setRollNo(int rollNo)
	{
		this.rollNo=rollNo;
	}
	public int getRollNo()
	{
		return rollNo;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String GetName()
	{
		return name;
	}
}