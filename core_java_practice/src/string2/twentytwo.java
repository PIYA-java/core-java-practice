package string2;

public class twentytwo {

	public static void main(String[] args) {
		String s="12345";
		boolean result=true;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)<'0'|| s.charAt(i)>'9')
			{
				result=false;
				break;
			}
		}
		if(result)
			System.out.println("Only Digits");
		else
			System.out.println("Not only digits");

	}

}
