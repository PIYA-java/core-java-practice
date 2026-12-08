package methodsInJava;

public class ten {

	public static void main(String[] args) {
		h.palindrome(121);

	}

}
class h
{
	static void palindrome(int n)
	{
		int original=n;
	int rev=0;
	while(n>0)
	{
		int r=n%10;
		rev=rev*10+r;
		n=n/10;
	}
	if(original==rev)
	System.out.println("Palindrome");
	else
		System.out.println("Not palindrome");
	
	}
}