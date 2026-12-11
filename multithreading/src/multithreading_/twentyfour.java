package multithreading_;

import java.util.ArrayList;
import java.util.Objects;

public class twentyfour {

	public static void main(String[] args) {
		EmployeeManagement em=new EmployeeManagement();
		em.addremove();
		

	}

}
class Employee1
{
	int id;
	String name;
	String email;
	public Employee1(int id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(email, id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(email, other.email) && id == other.id && Objects.equals(name, other.name);
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
class EmployeeManagement
{
	ArrayList<Employee1> arr=new ArrayList<Employee1>();
	public void addremove()
	{
		int counter=0;
		while(true)
		{
			Employee1 emp=new Employee1(counter,"abc","abc@gmail.com");
			if(arr.size()<10)
			{
				System.out.println("additing the employee");
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				arr.add(emp);
				counter++;
			}
			else
			{
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("size is greater than 10 so removing the employee");
				Employee1 emp2=arr.remove(0);
				System.out.println("removed employee"+emp.getId());
			}
		}
	}
}