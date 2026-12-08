package string2;

public class twentyseven {

	public static void main(String[] args) {
		String s="abcabcbb";
		String result="";
		for(int i=0;i<s.length();i++)
		{
			String temp="";
			for(int j=0;j<s.length();j++)
			{
				String c=""+s.charAt(j);
				if(temp.contains(c))
					break;
				temp=temp+c;
			}
			if(temp.length()>result.length())
				result=temp;
		}
		System.out.println(result);

	}

}
