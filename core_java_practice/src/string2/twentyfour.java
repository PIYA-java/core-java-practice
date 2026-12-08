package string2;

public class twentyfour {

	public static void main(String[] args) {
		String s="java123";
		boolean result=true;
		for(int i=0;i<s.length();i++)
		{
			if(!Character.isLetterOrDigit(s.charAt(i)))
			{
				result=false;
				break;
			}
		}
		if(result)
			System.out.println("Alphanumeric");
		else
			System.out.println("Not alphanumeric");

	}

}
