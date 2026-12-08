package string;

public class fourteen {

	public static void main(String[] args) {
		String s="Java@123!";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(!Character.isLetterOrDigit(ch)&&ch!=' ')
			{
				count++;
			}
		}
		System.out.println(count);

	}

}
