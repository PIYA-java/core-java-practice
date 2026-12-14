package Encapsulation;

public class third {

	public static void main(String[] args) {
	student1 s=new student1();
	s.setRollNo(101);
	s.setName("Priyanka");
	s.setMarks(85);
	System.out.println("Roll No :"+s.getRollNo());
	System.out.println("Name :"+s.getName());
	System.out.println("Marks :"+s.getMarks());
	

	}

}
class student1
{
	private int rollNo;
	private String name;
	private int marks;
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
	public String getName()
	{
		return name;
	}
	public void setMarks(int marks)
	{
		this.marks=marks;
	}
	public int getMarks()
	{
		return marks;
	}
}