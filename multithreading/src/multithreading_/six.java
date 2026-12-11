package multithreading_;

public class six {

	public static void main(String[] args) throws InterruptedException {
		MyThread t=new MyThread();
		t.start();
		t.join();
		
		System.out.println("Main Thread");

	}

}
class MyThread extends Thread
{
	public void run()
	{
		for(int i=1;i<=3;i++)
		{
			try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}
}
