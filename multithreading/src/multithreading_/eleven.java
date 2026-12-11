package multithreading_;

public class eleven {

	public static void main(String[] args) throws InterruptedException {
		Thread t=new Thread(()->{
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
 
		});
		t.start();
		t.join();
		
		
		System.out.println("Hello !");
	}

}
