package GetterSetter;

public class second {

	public static void main(String[] args) {
		employee e=new employee();
		e.setName("Priyanka");
e.setSalary(55000);

System.out.println("Name :"+e.getName());
System.out.println("Salary :"+e.getSalary());

}

}
class employee
{
private String name;
private double salary;
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return name;
}
public void setSalary(double salary)
{
this.salary=salary;
}
public double getSalary()
{
return salary;
}
}