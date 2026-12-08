package string2;

public class six {

	public static void main(String[] args) {
		String s="java programming language";
		String[]a=s.split(" ");
		
		String longest=a[0];
		for(int i=1;i<a.length;i++)
		{
			if(a[i].length()>longest.length())
				longest=a[i];
		}
		System.out.println(longest);


	}

}
