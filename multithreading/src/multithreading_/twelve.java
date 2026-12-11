package multithreading_;

public class twelve {

	public static void main(String[] args) {
		threads t=new threads();
		t.start();

	}

}
class threads extends Thread
{
	public void run()
	{
	for(int i=1;i<=10;i++)
	{
	try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		if(i%2==0)
		{
			System.out.println("Even ="+i);
		}
		else
		{
			System.out.println("Odd ="+i);
		}

	}
	}
}
