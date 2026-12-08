package methodsStringAndArray;

public class stringMethods {

	public static void main(String[] args) {
		
//		String a="java";
//		String b="JAVA";
//		System.out.println(a.compareToIgnoreCase(b));
		
//		String s="banana";
//		System.out.println(s.lastIndexOf('a'));
		
//		String s="java programming";
//		System.out.println(s.substring(0, 4));
		
//		String s="java234";
//		System.out.println(s.replaceAll("[0-9]", " "));
		
//		String s="java java";
//		System.out.println(s.replaceFirst("java", "python"));
		
//		String s="java";
//		byte[]a=s.getBytes();
//		for(int i=0;i<a.length;i++)
//		{
//			System.out.println(a[i]);
//		}
		
//		int a=100;
//		String s=String.valueOf(a);
//		System.out.println(s);
		
//		String s=String.join("-", "java","python","c++");
//		System.out.println(s);
		
//		String s="12345";
//		System.out.println(s.matches("[0-9]+"));
		
		String a=new String("java");
		String b=a.intern();
		System.out.println(b);
		

	}

}
