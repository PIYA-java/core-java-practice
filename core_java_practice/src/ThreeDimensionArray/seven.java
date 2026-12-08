package ThreeDimensionArray;

public class seven {

	public static void main(String[] args) {
		int [][][]a= {{
			{10,-20},{-30,40}},
				{{50,-60},{-70,80}}};
			int positive=0,negative=0;
			for(int i=0;i<a.length;i++)
			{
				for(int j=0;j<a[i].length;j++)
				{
					for(int k=0;k<a[i][j].length;k++)
					{
						if(a[i][j][k]>0)
							positive++;
						else
							negative++;
					}
				}
			}
		System.out.println("Positive ="+positive);
		System.out.println("Negative ="+negative);

	}

}
