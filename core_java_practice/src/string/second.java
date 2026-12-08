package string;

public class second {

	public static void main(String[] args) {
		String s="Hello Java";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			System.out.println(s.charAt(i));
			count++;
		}
		System.out.println("Count="+count);

	}

}
