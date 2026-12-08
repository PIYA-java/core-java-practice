package string2;

public class twentythree {

	public static void main(String[] args) {
		String s="java";
		boolean result=true;
		for(int i=0;i<s.length();i++)
		{
			if(!Character.isLetter(s.charAt(i)))
			{
				result=false;
				break;
			}
		}
		if(result)
			System.out.println("Only Alphabets");
		else
			System.out.println("Not only alphabets");

	}

}
