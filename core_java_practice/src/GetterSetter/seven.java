package GetterSetter;

public class seven {

	public static void main(String[] args) {
		AC t=new AC();
		t.setTemperature(24);

System.out.println("Temperature :"+t.getTemperature());

}

}
class AC
{

private int temperature;

public void setTemperature(int temperature)
{
	if(temperature >=10 && temperature<=30)
	{
this.temperature=temperature;;
}
}
public int getTemperature()
{
return temperature;
}
}