package multithreading_;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class twentyeight {

	public static void main(String[] args) {
	Runnable run1=()->{
		System.out.println("Reminder");
	};
	
	Runnable run2=()->{
		System.out.println("Happy Birthday Pappa ");
	};
	
	
	ScheduledExecutorService ex=Executors.newSingleThreadScheduledExecutor();
	
	ex.schedule(run1, 10, TimeUnit.SECONDS);
	ex.schedule(run2, 20, TimeUnit.SECONDS);
	
	ex.shutdown();


	}

}
