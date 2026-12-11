package multithreading_;

import java.util.ArrayList;

public class twentyfive {

	public static void main(String[] args) {
		 sharedResources sr=new sharedResources();
		 Thread pt=new Thread(()->{
			 while(true)
			 {
				 try {
					sr.producer();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				 try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			 }
		 });
		 
		 Thread ct=new Thread(()->{
			 while(true)
			 {
				 try {
					sr.consumer();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				 try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			 }
		 });
		 pt.start();
		 ct.start();

	}

}
class sharedResources
{
	ArrayList<Integer> arr=new ArrayList<Integer>();
	int counter=1;
	public synchronized void producer() throws InterruptedException
	{
		while(arr.size()>=10)
		{
			System.out.println("Memory full going to the waiting state");
			wait();
		}
		System.out.println("producing elements..");
		arr.add(counter);
		counter++;
		System.out.println("notifying consumer");
		notify();
	}
	public synchronized void consumer() throws InterruptedException
	{
		while(arr.isEmpty())
		{
		System.out.println("nothing to remove going to eaiting state");
		wait();
	}
		System.out.println("removing the elements..");
		System.out.println(arr.remove(0));
		System.out.println("notifying producer");
		notify();
}
}