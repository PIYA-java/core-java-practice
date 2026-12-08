package methodsInJava;

public class thirtyseven {

	public static void main(String[] args) {
		J1 j=new J1();
		System.out.println("Reverse number ="+j.reverse(1234));

	}

}
class J1
{
	int reverse(int n)
	{
		int rev=0;
		while(n>0)
		{
			int r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		return rev;
	}
}