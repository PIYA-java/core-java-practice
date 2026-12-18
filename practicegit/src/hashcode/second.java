package hashcode;

public class second {

	public static void main(String[] args) {
		employee e=new employee();
		System.out.println(e.hashCode());
	}
	

	

}
class employee
{
	public int hashCode()
	{
		return 500;
	}	
}