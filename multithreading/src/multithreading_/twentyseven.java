package multithreading_;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class twentyseven {

	public static void main(String[] args) {
		Runnable run=()->{
			for(int i=1;i<=10;i++)
			{
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if(i%2==0)
					System.out.println(Thread.currentThread().getName()+":"+i);
			}
		};
		Runnable run2=()->{
			for(int i=1;i<=10;i++)
			{
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if(i%2!=0)
					System.out.println(Thread.currentThread().getName()+":"+i);
			}
		};
		
		ExecutorService ex=Executors.newFixedThreadPool(2);
		//ExecutorService ex=Executors.newSingleThreadExecutor();
//		ExecutorService ex=Executors.newCachedThreadPool();
//		
//		ExecutorService ex1=Executors.newFixedThreadPool(2);
		
		ex.execute(run);
		ex.execute(run2);
		
		ex.shutdown();
		
//		ex1.execute(run);
//		ex1.execute(run2);
//		
//		
//		ex1.shutdown();
//		

	}

}
