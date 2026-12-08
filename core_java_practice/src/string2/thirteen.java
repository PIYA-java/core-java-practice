package string2;

public class thirteen {

	public static void main(String[] args) {
		String a="abcd";
		String b="cdab";
		if(a.length()==b.length() && (a+a).contains(b))
		{
			System.out.println("Rotation");
		}
		else
		{
			System.out.println("Not rotation");
		}

	}

}
