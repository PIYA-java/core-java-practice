package multithreading_;

public class thirty {

	public static void main(String[] args) {
	System.out.println("DEMO");
	sharedResource sr=new sharedResource();
Thread t1=new Thread(()->{
	sr.reader();
});
Thread t2=new Thread(()->{
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	sr.writer();
});
t1.start();
t2.start();
	}

}
class sharedResource
{
	volatile boolean flag=true;
	public void reader()
	{
		while(flag)
		{
			
		}
		System.out.println("Reader Stopped......");
		
	}
	public void writer()
	{
		flag=false;
	}
}