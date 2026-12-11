package multithreading_;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class twentynine {

	public static void main(String[] args) throws Exception {
		
//		Callable<String> c=()->{
//			return "Hello World!";
//		};
//		System.out.println(c.call());
//		
//		Runnable run=()->{
//			System.out.println("Hey !");
//		};
//		run.run();
		
		
//		Callable<Integer> c=()->{
//			return 200+78;
//		};
//		System.out.println(c.call());
		
		
		Callable<String> c=()->{
			return "Priyanka";
		};
		
		ExecutorService ex=Executors.newFixedThreadPool(1);
		
		Future<String> f=ex.submit(c);
		System.out.println(f.get());
		
		ex.shutdown();
		}
		}

	


