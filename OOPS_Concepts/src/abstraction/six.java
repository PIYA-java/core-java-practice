package abstraction;

public class six {
	static void showwork(employee5 e)
	{
		System.out.println(e.work());
	}

	public static void main(String[] args) {
		developer5 d=new developer5();
		showwork(d);

	}

}
abstract class employee5
{
	abstract String work();
}
class developer5 extends employee5
{
	String work()
	{
		return "developer writes java code";
	}
}
