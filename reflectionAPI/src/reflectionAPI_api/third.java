package reflectionAPI_api;

import java.lang.reflect.Field;

public class third {

	public static void main(String[] args) throws ClassNotFoundException {
		
		
		Class<?> cls=Class.forName("reflectionAPI_api.Employee1");
		
   Field[] fields=cls.getDeclaredFields();
   
   for(int i=0;i<fields.length;i++)
	{
		System.out.println(fields[i]);
	}
	System.out.println(fields.length);
	}

}

class Employee1
{
	int a;
	public String name;
	private int b;
	public String email;
}
