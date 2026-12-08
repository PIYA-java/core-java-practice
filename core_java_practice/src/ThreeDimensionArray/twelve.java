package ThreeDimensionArray;

import java.util.Scanner;

public class twelve {

	public static void main(String[] args) {
		 Scanner sc=new  Scanner(System.in);
		 int [][][]a=new int[2][2][2];
		 System.out.println("Enter 8 number :");
		 for(int i=0;i<a.length;i++)
			 for(int j=0;j<a[i].length;j++)
					
					for(int k=0;k<a[i][j].length;k++)
						a[i][j][k]=sc.nextInt();
		 System.out.println("3D Array");
		 for(int i=0;i<a.length;i++)
		 {
			 for(int j=0;j<a[i].length;j++)
			 {
					
					for(int k=0;k<a[i][j].length;k++)
						System.out.print(a[i][j][k]+" ");
		 System.out.println();
		 }
			 System.out.println();
		 }

	}

}
