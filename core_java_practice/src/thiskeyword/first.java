package thiskeyword;

public class first {

	public static void main(String[] args) {
	student s=new student();
	s.setData(209, "Priya");
	s.display();
	}

}
class student
{
	int id;
	String name;
	void setData(int id,String name)
	{
	this.id=id;
	this.name=name;
	}
	void display()
	{
		System.out.println("Students ID :"+id);
		System.out.println("Students name :"+name);
	}
}