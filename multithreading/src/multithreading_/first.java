package multithreading_;

public class first {

	public static void main(String[] args) {
//		Thread t=new Thread(()-> {
//			for(int i=1;i<=10;i++)
//			{
//				try {
//					Thread.sleep(1000);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//				if(i%2==0)
//				{
//					System.out.println("Even :"+i);
//				}
//			}
//			
//		}
//		);
//		t.run();
		thread t=new thread();
		t.start();

	}

}
class thread extends Thread
{
	public void run()
	{
		for(int i=1;i<=10;i++)
		{
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(i%2==0)
			{
				System.out.println("Even :"+i);
			}
		}

	}
}
