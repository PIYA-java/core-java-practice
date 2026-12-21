package inheritance;

public class eight {

	public static void main(String[] args) {
		employee2 e=new employee2();
		e=new developer();
		e.work();
		e=new tester();
		e.work();

	}

}
class employee2
{
	void work()
	{
		System.out.println("employee works");
	}
}
class developer extends employee2
{
	void work()
	{
		System.out.println("developers writes code");
	}
}
class tester extends employee2
{
	void work()
	{
		System.out.println("tester test software");
	}
}