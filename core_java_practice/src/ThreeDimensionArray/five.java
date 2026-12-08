package ThreeDimensionArray;

public class five {

	public static void main(String[] args) {
		int [][][]a= {{
			{10,21},{30,41}},
				{{50,61},{70,81}}};
			int even=0,odd=0;
			for(int i=0;i<a.length;i++)
			{
				for(int j=0;j<a[i].length;j++)
				{
					for(int k=0;k<a[i][j].length;k++)
					{
						if(a[i][j][k]%2==0)
							even++;
						else
							odd++;
					}
				}
			}
		System.out.println("Even ="+even);
		System.out.println("Odd ="+odd);
	}

}
