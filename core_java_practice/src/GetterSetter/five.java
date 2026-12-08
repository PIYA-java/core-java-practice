package GetterSetter;

public class five {

	public static void main(String[] args) {
		mobile m=new mobile();
		m.setBrand("samsung");
m.setPower(true);
System.out.println("Name :"+m.getBrand());
System.out.println("Price :"+m.getPower());

}

}
class mobile
{
	private String brand;
private boolean power;

public void setBrand(String brand)
{
this.brand=brand;
}
public String getBrand()
{
return brand;
}
public void setPower(boolean power)
{
		this.power=power;
}
public boolean getPower()
{
return power;
}
}