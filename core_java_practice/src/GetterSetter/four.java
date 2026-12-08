package GetterSetter;

public class four {

	public static void main(String[] args) {
		product p=new product();
		p.setID(101);
		p.setName("Laptop");
p.setPrice(220008.89);
System.out.println("ID :"+p.getID());
System.out.println("Name :"+p.getName());
System.out.println("Price :"+p.getPrice());

}

}
class product
{
	private int id;
private String name;
private double price;
public void setID(int id)
{
	this.id=id;
}
public int getID()
{
	return id;
}
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return name;
}
public void setPrice(double price)
{
		this.price=price;
}
public double getPrice()
{
return price;
}
}