package stringArray;

public class five {

	public static void main(String[] args) {
		String s="banana";
		char []a=s.toCharArray();
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			for(int j=0;j<a.length;j++)
			{
				if(a[i]==a[j])
					count++;
			}
			if(i==s.indexOf(a[i]))
				System.out.println(a[i]+"="+count);
		}

	}

}
