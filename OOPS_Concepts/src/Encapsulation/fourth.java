package Encapsulation;

public class fourth {

	public static void main(String[] args) {
		product p=new product();
		p.setName("Laptop");
		p.setPrice(50000);
		System.out.println("Products :"+p.getName());
		System.out.println("Price :"+p.getPrice());
	}

}
class product
{
	private String name;
	private int price;
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setPrice(int price)
	{
		if(price>0)
		{
		this.price=price;
	}
		else
		{
			System.out.println("Price must be greater than 0");
		}
	}
	public int getPrice()
	{
		return price;
	}
}