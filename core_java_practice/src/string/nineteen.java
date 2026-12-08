package string;

public class nineteen {

	public static void main(String[] args) {
		String s="Java123";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c>='0'&&c<='9')
			{
				
				System.out.print(c+" ");
			}				}
			
	}

}
