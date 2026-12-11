package multithreading_;

public class thirteen {

	public static void main(String[] args) {
		counter1 count=new counter1();
		System.out.println(count.getCounter());
		count.increase();
		count.increase();
		System.out.println(count.getCounter());


	}

}
class counter1
{
	int counter=0;
	public void increase()
	{
		this.counter++;
	}
	public int getCounter()
	{
		return this.counter;
	}
}
