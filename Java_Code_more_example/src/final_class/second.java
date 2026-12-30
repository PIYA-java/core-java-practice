package final_class;

public class second {

	public static void main(String[] args) {
		vehicle v=new vehicle();
		v.start();
	}

}
final class vehicle
{
	void start()
	{
		System.out.println("vehicle starts");
	}
}
//class car extends vehicle
//{
//	cannot extends final class
//}