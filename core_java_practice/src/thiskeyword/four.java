package thiskeyword;

public class four {

	public static void main(String[] args) {
		calculator c=new calculator();
		c.calculate();

	}

}
class calculator
{
	void add()
	{
		System.out.println("Addition");
	}
	void subtract()
	{
		System.out.println("Subtraction");
	}
	void calculate()
	{
		this.add();
		this.subtract();
		System.out.println("calculation complete");
	}
}