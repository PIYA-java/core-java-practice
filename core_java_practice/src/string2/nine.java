package string2;

public class nine {

	public static void main(String[] args) {
		String s="java is just amazing";
		String []a=s.split(" ");
		int count=0;
		for(int i=0;i<a.length;i++)
		{if(a[i].charAt(0)=='a')
			count++;
		
		}
		System.out.println(count);


	}

}
