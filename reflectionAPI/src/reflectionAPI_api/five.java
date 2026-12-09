package reflectionAPI_api;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class five {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
		Class<?> cls=Class.forName("reflectionAPI_api.students1");
		Constructor<?> cons=cls.getDeclaredConstructor(int.class,String.class);
		
		cons.trySetAccessible();
		Object obj=cons.newInstance(222,"dharashiv");
		
		Method m=cls.getDeclaredMethod("display",String.class);
		m.trySetAccessible();
		m.invoke(null,"Dharashiv");
		
		Field f=cls.getDeclaredField("city");
		f.trySetAccessible();
		System.out.println(f.get(null));
		
		f.set(obj,"mumbai");
		System.out.println(f.get(null));
	}

}
class students1
{
	private static String city="Pune";
	private static void display(String s1)
	{
		System.out.println("Hello "+s1);
	}
	private students1(int i,String s)
	{
		System.out.println(i+s.length());
		System.out.println("*****");
	}
	
}

	
