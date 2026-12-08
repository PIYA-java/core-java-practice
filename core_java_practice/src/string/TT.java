package string;

public class TT {

	public static void main(String[] args) {
		String s="Programming";
		String result="";
		for(int i=0;i<s.length();i++)
		{
			String c=""+s.charAt(i);
			if(!result.contains(c))
				result=result+c;
		}
		System.out.println(result);

	}

}
