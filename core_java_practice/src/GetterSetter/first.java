package GetterSetter;

public class first {

	public static void main(String[] args) {
		student s=new student();
				s.setName("Priyanka");
		s.setAge(22);
		
		System.out.println("Name :"+s.getName());
		System.out.println("Age :"+s.getAge());

	}

}
class student
{
	private String name;
	private int age;
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	public int getAge()
	{
		return age;
	}
}