package multithreading_;

public class eight {

	public static void main(String[] args) throws InterruptedException {
		// join() using runnable
		
   MyTask obj=new MyTask();
   Thread t=new Thread(obj);
   t.start();
   t.join();
   
   System.out.println("Main method completed");
   

	}

}
class MyTask implements Runnable
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}
}
