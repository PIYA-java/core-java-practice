package string2;

public class ten {

	public static void main(String[] args) {
		String s="java is easy java is powerful.";
		String []a=s.split(" ");
		for(int i=0;i<a.length;i++)
			
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i].equals(a[j]))
				{
					System.out.println(a[i]);
					break;
				}
			}
		}


	}

}
