package covarient_return_type;

public class second {

	public static void main(String[] args) {
		car c=new car();
		car result=c.getvehicle()
;
		System.out.println(result);
	}

}
class vehicle
{
	vehicle getvehicle()
	{
		System.out.println("vehicle object");
		return new vehicle();
	}
}
class car extends vehicle
{
	car getvehicle()
	{
		System.out.println("car object");
		return new car();
	}

	@Override
	public String toString() {
		return "car []";
	}
	
}