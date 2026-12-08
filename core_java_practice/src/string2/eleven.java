package string2;

public class eleven {

	public static void main(String[] args) {
		String s="java is easy java is powerful.";
		String []a=s.split(" ");
		String result=" ";
		for(int i=0;i<a.length;i++)
		{
			if(!result.contains(a[i]))
				result=result+a[i];
		}
		System.out.println(result);


	}

}
