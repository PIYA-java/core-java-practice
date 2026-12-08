package string2;

public class seven {

	public static void main(String[] args) {
		String s="java is easy";
		String[]a=s.split(" ");
		String shortest=a[0];
		for(int i=1;i<a.length;i++)
		{
			if(a[i].length()<shortest.length())
				shortest=a[i];
		}
		System.out.println(shortest);



	}

}
