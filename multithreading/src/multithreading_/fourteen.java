package multithreading_;

public class fourteen {

	public static void main(String[] args) throws InterruptedException {
		Counter count1=new Counter();
		thread01 t1=new thread01();
		thread02 t2=new thread02();
		t1.count=count1;
		t2.count=count1;
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(count1.getCounter());
		
	}

}
class Counter
{
	int counter=0;
	public synchronized void increase()
	{
		this.counter++;
	}
	public int getCounter()
	{
		return this.counter;
	}
}
class thread01 extends Thread
{
	Counter count;
	public void run()
	{
		for(int i=1;i<=100000;i++)
		{
			count.increase();
		}
	}
}
class thread02 extends Thread
{
	Counter count;
	public void run()
	{
		for(int i=1;i<=100000;i++)
		{
			count.increase();
		}
	}
}