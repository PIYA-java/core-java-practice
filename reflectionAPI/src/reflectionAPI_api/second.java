package reflectionAPI_api;

import java.lang.reflect.Method;

public class second {

	public static void main(String[] args) throws ClassNotFoundException {
		Class<?> cls=Class.forName("reflectionAPI_api.Employee");
		//Method[] methods=cls.getDeclaredMethods();
		
		
		Method[] methods=cls.getMethods();
		
		for(int i=0;i<methods.length;i++)
		{
			System.out.println(methods[i]);
		}
		System.out.println(methods.length);

	}

}
class Employee
{
	private void print()
	{
		System.out.println("****");
	}
	public void display(String name)
	{
		System.out.println(name);
	}
	public int add(int i,int j)
	{
		return i+j;
	}
}
