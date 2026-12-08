package stringArray;

public class seven {

	public static void main(String[] args) {
		String s="madam";
		char []a=s.toCharArray();
		boolean result=true;
		for(int i=0;i<a.length/2;i++)
		{
			if(a[i]!=a[a.length-1-i])
			{
				result=false;
				break;
			}
		}
		if(result)
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");

	}

}
