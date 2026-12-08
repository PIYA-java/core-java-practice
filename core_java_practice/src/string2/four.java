package string2;

public class four {

	public static void main(String[] args) {
		String s="java is very easy";
		String[]a=s.split(" ");
		for(int i=0;i<a.length;i++)
		{
			String rev=" ";
			for(int j=a[i].length()-1;j>=0;j--)
			{
				rev=rev+a[i].charAt(j);
			}
			System.out.println(rev+" ");
		}
	}

}
