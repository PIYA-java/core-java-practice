package classpractice;

import java.util.ArrayList;
import java.util.List;

public class p7 {

	public static void main(String[] args) {
List<employee>list=new ArrayList<>();
list.add(new employee(1,"piya",50000));
list.add(new employee(2,"priya",51000));
list.add(new employee(3,"riya",50070));
list.add(new employee(4,"siya",52000));
System.out.println(list);
list.stream()
.sorted((o1,o2)->{
	return Double.compare(o1.salary, o2.salary);
})
.limit(2)
.skip(1)
.forEach((i)->{System.out.println(i);}
);




	}

}
class employee
{
	
	int empid;
	String name;
	double salary;
	
	public employee(int empid, String name, double salary) {
		super();
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "employee [empid=" + empid + ", name=" + name + ", salary=" + salary + "]";
	}
	
}
