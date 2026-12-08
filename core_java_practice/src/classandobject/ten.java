package classandobject;

public class ten {

	public static void main(String[] args) {
		calculator cal=new calculator();
		cal.add(90,5);
		cal.mul(5, 2);
	}
}
		
		
		
		class calculator
		{
			void add(int a,int b)
			{
				System.out.println("Addition ="+(a+b));
			}
			void mul(int a,int b)
			{
				System.out.println("Multiplication ="+(a*b));
			}
		}