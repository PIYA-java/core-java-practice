package GetterSetter;

public class six {

	public static void main(String[] args) {
		student1 s=new student1();
		s.setName("Priyanka");
s.setMark(94);

System.out.println("Name :"+s.getName());
System.out.println("Mark :"+s.getMark());

}

}
class student1
{
private String name;
private int mark;
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return name;
}
public void setMark(int mark)
{
	if(mark>=0 && mark<=100)
	{
this.mark=mark;
}
}
public int getMark()
{
return mark;
}
}