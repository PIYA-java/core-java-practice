package multithreading_;

public class nineteen {

	public static void main(String[] args) throws InterruptedException {
		temperature t=new temperature();
		temperature tt=new temperature();
		
		Thread t1=new Thread(()->{
			for(int i=1;i<=10000;i++)
				{
				t.increase();
			}
			
		});
		
		Thread t2=new Thread(()->{
			for(int i=1;i<=10000;i++)
			{
			tt.increase();
		}
		});
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(t.temp);
		System.out.println(tt.temp);

	}

}
class temperature
{
	static int temp=0;
	public static void increase()
	{synchronized(temperature.class) {
		temp++;
	}
}}
