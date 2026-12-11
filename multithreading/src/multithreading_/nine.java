package multithreading_;

public class nine {

	public static void main(String[] args) throws InterruptedException {
		
Thread t=new Thread(()->{
	for(int i=1;i<=3;i++)
	{
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(i);
	}
});

t.start();
t.join();

System.out.println("Main thread completed");
	}

}
