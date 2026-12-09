package reflectionAPI_api;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class four {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		
		Class<?> cls=Class.forName("reflectionAPI_api.students");
		Constructor<?> cons=cls.getDeclaredConstructor(int.class,String.class);
		
		cons.trySetAccessible();
		Object obj=cons.newInstance(222,"dharashiv");
		
		Method m=cls.getDeclaredMethod("display",String.class);
		m.trySetAccessible();
		m.invoke(obj,"Dharashiv");
		
		Field f=cls.getDeclaredField("city");
		f.trySetAccessible();
		System.out.println(f.get(obj));
		
		f.set(obj,"mumbai");
		System.out.println(f.get(obj));
	}

}
class students
{
	private String city="Pune";
	private void display(String s1)
	{
		System.out.println("Hello "+s1);
	}
	private students(int i,String s)
	{
		System.out.println(i+s.length());
		System.out.println("*****");
	}
	
}
