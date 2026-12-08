package string2;

public class second {

	public static void main(String[] args) {
		String s="java is easy java is powerful.";
		String word="java";
		String []a=s.split(" ");
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i].equals(word))
				count++;
		}
		System.out.println(count);

	}

}
