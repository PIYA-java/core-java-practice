package super_in_Java;

public class six {

	public static void main(String[] args) {
		child3 c=new child3();
		

	}

}
class parent3
{
	parent3()
	{
		System.out.println("parent constructor");
	}
}
class child3 extends parent3
{
	child3()
	{
		super();
		System.out.println("child constructor");
		
	}
}